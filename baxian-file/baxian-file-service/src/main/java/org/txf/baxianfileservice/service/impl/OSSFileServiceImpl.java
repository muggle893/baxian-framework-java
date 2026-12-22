package org.txf.baxianfileservice.service.impl;

import com.aliyun.oss.OSSClient;
import com.aliyun.oss.common.utils.BinaryUtil;
import com.aliyun.oss.model.CannedAccessControlList;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.txf.baxiancommondomain.domain.ResultCode;
import org.txf.baxiancommondomain.exception.ServiceException;
import org.txf.baxianfileservice.config.OSSProperties;
import org.txf.baxianfileservice.constants.OSSConstants;
import org.txf.baxianfileservice.domain.dto.FileDTO;
import org.txf.baxianfileservice.domain.dto.SignDTO;
import org.txf.baxianfileservice.service.FileService;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.io.InputStream;
import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
@Slf4j
@ConditionalOnProperty(value = "storage.type", havingValue = "oss")
public class OSSFileServiceImpl implements FileService {
    @Autowired
    private OSSClient ossClient;

    @Autowired
    private OSSProperties ossProperties;

    /**
     * 文件上传
     * @param file  要上传的文件对象
     * @return      返回文件DTO对象
     */
    @Override
    public FileDTO upload(MultipartFile file) {
        try {
            InputStream inputStream = file.getInputStream();
            //获取原始的⽂件名
            String originalFilename = file.getOriginalFilename();
            String extName =
                    originalFilename.substring(originalFilename.lastIndexOf(".")+1);
            //在oss中存储名字就是UUID + ⽂件的后缀名
            String objectName = ossProperties.getPathPrefix() +
                    UUID.randomUUID()+"."+extName;
            ObjectMetadata objectMetadata = new ObjectMetadata();
            // set public read
            objectMetadata.setObjectAcl(CannedAccessControlList.PublicRead);
            // 创建PutObjectRequest对象。
            PutObjectRequest putObjectRequest = new
                    PutObjectRequest(ossProperties.getBucketName(), objectName,
                    inputStream,objectMetadata);
            // 创建PutObject请求。
            PutObjectResult putObjectResult =
                    ossClient.putObject(putObjectRequest);
            if (putObjectResult == null ||
                    StringUtils.isBlank(putObjectResult.getRequestId())) {
                log.error("上传oss异常putObjectResult未正常返回: {}",
                        putObjectRequest);
                throw new ServiceException(ResultCode.OSS_UPLOAD_FAILED);
            }
            FileDTO sysFileDTO = new FileDTO();
            sysFileDTO.setUrl(ossProperties.getBaseUrl() + objectName);
            sysFileDTO.setKey(objectName);
            sysFileDTO.setName(new File(objectName).getName());
            return sysFileDTO;
        } catch (Exception e) {
            log.error("上传oss异常", e);
            throw new ServiceException(ResultCode.OSS_UPLOAD_FAILED);
        }
    }

    /**
     * 直传签名生成
     * @return  返回生成的签名DTO对象
     */
    @Override
    public SignDTO sign() {
        try {
            // 从配置类中拿到accesskeyid和accesskeysecret
            String accesskeyid =  ossProperties.getAccessKeyId();
            String accesskeysecret =  ossProperties.getAccessKeySecret();

            // 步骤1：创建policy。
            ObjectMapper mapper = new ObjectMapper();


            // 设置过期时间
            OffsetDateTime expireDateTime = OffsetDateTime
                    .now(ZoneOffset.UTC)
                    .plusSeconds(ossProperties.getExpire());
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern(OSSConstants.EXPIRE_DATETIME_FORMAT);
            String expireDateTimeStr = timeFormatter.format(expireDateTime);
            Map<String, Object> policy = new HashMap<>();
            policy.put("expiration", expireDateTimeStr);

            List<Object> conditions = new ArrayList<>();

            Map<String, String> bucketCondition = new HashMap<>();
            bucketCondition.put("bucket", ossProperties.getBucketName());
            conditions.add(bucketCondition);

            Map<String, String> signatureVersionCondition = new HashMap<>();
            signatureVersionCondition.put("x-oss-signature-version", OSSConstants.SIGN_VERSION);
            conditions.add(signatureVersionCondition);

            Map<String, String> credentialCondition = new HashMap<>();
            String signReqDate = DateTimeFormatter.ofPattern(OSSConstants.SIGN_REQUEST_DATE_FORMAT).format(LocalDate.now());

            String x_oss_credential = accesskeyid + "/" + signReqDate + "/" + ossProperties.getRegion() + "/oss/aliyun_v4_request";
            credentialCondition.put("x-oss-credential", x_oss_credential); // 替换为实际的 access key id
            conditions.add(credentialCondition);

            Map<String, String> dateCondition = new HashMap<>();

            Instant now = Instant.now();
            // 签名请求时间
            String x_oss_date = DateTimeFormatter
                    .ofPattern(OSSConstants.SIGN_REQUEST_DATETIME_FORMAT)
                    .withZone(ZoneOffset.UTC)
                    .format(now);

            dateCondition.put("x-oss-date", x_oss_date);
            conditions.add(dateCondition);

            conditions.add(Arrays.asList("content-length-range", ossProperties.getMinLen(), ossProperties.getMaxLen()));
            conditions.add(Arrays.asList("eq", "$success_action_status", "200"));


            policy.put("conditions", conditions);

            String jsonPolicy = mapper.writeValueAsString(policy);
            // 步骤2：构造待签名字符串（StringToSign）。
            String stringToSign = new String(Base64.encodeBase64(jsonPolicy.getBytes()));
            System.out.println(stringToSign);

            // 步骤3：计算SigningKey。
            byte[] dateKey = hmacsha256(("aliyun_v4" + accesskeysecret).getBytes(), signReqDate);
            byte[] dateRegionKey = hmacsha256(dateKey, ossProperties.getRegion());
            byte[] dateRegionServiceKey = hmacsha256(dateRegionKey, "oss");
            byte[] signingKey = hmacsha256(dateRegionServiceKey, "aliyun_v4_request");

            // 步骤4：计算Signature。
            byte[] result = hmacsha256(signingKey, stringToSign);
            String signature = BinaryUtil.toHex(result);
            System.out.println("signature:" + signature);
            SignDTO signDTO = new SignDTO();
            signDTO.setSignature(signature);
            signDTO.setXOSSDate(x_oss_date);
            signDTO.setHost(ossProperties.getBaseUrl());
            signDTO.setPolicy(stringToSign);
            signDTO.setXOSSCredential(x_oss_credential);
            signDTO.setVersion(OSSConstants.SIGN_VERSION);
            signDTO.setUploadDir(ossProperties.getPathPrefix());
            return signDTO;
        } catch(Exception e) {
            log.error("生成直传签名失败", e);
            throw new ServiceException(ResultCode.PRE_SIGN_URL_FAILED);
        }
    }

    public static byte[] hmacsha256(byte[] key, String data) {
        try {
            // 初始化HMAC密钥规格，指定算法为HMAC-SHA256并使用提供的密钥。
            SecretKeySpec secretKeySpec = new SecretKeySpec(key, "HmacSHA256");

            // 获取Mac实例，并通过getInstance方法指定使用HMAC-SHA256算法。
            Mac mac = Mac.getInstance("HmacSHA256");
            // 使用密钥初始化Mac对象。
            mac.init(secretKeySpec);

            // 执行HMAC计算，通过doFinal方法接收需要计算的数据并返回计算结果的数组。
            byte[] hmacBytes = mac.doFinal(data.getBytes());

            return hmacBytes;
        } catch (Exception e) {
            throw new RuntimeException("Failed to calculate HMAC-SHA256", e);
        }
    }

}
