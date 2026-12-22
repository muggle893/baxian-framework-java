package org.txf.baxianfileservice.domain.dto;

import lombok.Data;

@Data
public class SignDTO {
    /**
     * 签名的字符串
     */
    private String signature;

    /**
     * 签名的版本
     */
    private String version;

    /**
     * policy表单域
     */
    private String policy;

    /**
     * 派生密钥的参数集
     */
    private String xOSSCredential;

    /**
     * 签名的日期
     */
    private String xOSSDate;

    /**
     * 上传的目录
     */
    private String uploadDir;

    /**
     * 得到签名后上传文件的地址
     */
    private String host;

    /**
     * 安全token
     */
    private String securityToken;
}
