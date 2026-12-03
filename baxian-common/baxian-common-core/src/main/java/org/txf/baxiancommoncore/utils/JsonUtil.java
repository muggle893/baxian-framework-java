package org.txf.baxiancommoncore.utils;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.txf.baxiancommoncore.exception.JsonConvertException;

import java.text.SimpleDateFormat;

@Slf4j
public class JsonUtil {

    private static ObjectMapper objectMapper;

    static {
        // 初始化
        objectMapper =
                JsonMapper.builder().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                        .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
                        .configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false)
                        .configure(DeserializationFeature.FAIL_ON_INVALID_SUBTYPE, false)
                        .configure(SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS,
                                false)
                        .configure(MapperFeature.USE_ANNOTATIONS, false)
                        .addModule(new JavaTimeModule())
                        .defaultDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"))
                        // todo: 时间格式等等常量需要定义，不然这些常量不知道是啥含义
                        .serializationInclusion(JsonInclude.Include.NON_NULL)
                        .build();
    }


    /**
     * 将对象转换为Json字符串
     * @param obj   要转换的对象
     * @return      返回对象转换后的Json字符串, 不允许为null
     * @param <T>   转化的对象的类型
     * @throws JsonConvertException 当对象为 null 或 JSON 序列化失败时抛出
     */
    public static <T> String objToStr(T obj) {
        if (obj == null) {
            throw new JsonConvertException("object is null");
        }
        if (obj instanceof String) {
            return (String)obj.toString();
        }
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            log.warn("Object Parse to String Fail!");
            throw new JsonConvertException("Object Parse to String Fail!", e);
        }
    }


    /**
     * 将对象转换为Json字符串，美化版本
     * @param obj   要转换的对象
     * @return      返回对象转换后的Json字符串, 不允许为null
     * @param <T>   转化的对象的类型
     * @throws JsonConvertException 当对象为 null 或 JSON 序列化失败时抛出
     */
    public static <T> String objToStrPretty(T obj) {
        if (obj == null) {
            throw new JsonConvertException("object is null");
        }
        if (obj instanceof String) {
            return (String)obj;
        }
        try {
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            log.warn("Object Parse to String Fail!");
            throw new JsonConvertException("Object Parse to String Fail!", e);
        }
    }

    /**
     * 把Json格式字符串转换为对象
     * @param jsonStr   Json格式字符串，不允许为null
     * @param clazz     目标类型Class对象
     * @return          返回目标类型的对象
     * @param <T>       目标类型
     * @throws JsonConvertException 当字符串为null或者长度为0，或者clazz参数为null，或者字符串转换为对象失败的时候抛出
     */
    public static <T> T strToObj(String jsonStr, Class<T> clazz) {
        if (jsonStr == null || clazz == null || jsonStr.length() == 0) {
            throw new JsonConvertException("jsonToObj fail, param error.");
        }
        try {
            return clazz.equals(String.class) ? (T)jsonStr :  objectMapper.readValue(jsonStr, clazz);
        } catch (JsonProcessingException e) {
            log.warn("String Parse to Object Fail!");
            throw new JsonConvertException("String Parse to Object Fail!", e);
        }
    }
}
