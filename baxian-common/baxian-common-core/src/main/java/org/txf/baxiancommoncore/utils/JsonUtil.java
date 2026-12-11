package org.txf.baxiancommoncore.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.extern.slf4j.Slf4j;
import org.txf.baxiancommoncore.exception.JsonConvertException;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Slf4j
public class JsonUtil {

    private static ObjectMapper objectMapper;

    static {
        // 创建 JavaTimeModule
        JavaTimeModule javaTimeModule = new JavaTimeModule();

        // 定义时间格式
        DateTimeFormatter dateTimeFormatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // LocalDateTime
        javaTimeModule.addSerializer(
                LocalDateTime.class,
                new LocalDateTimeSerializer(dateTimeFormatter)
        );
        javaTimeModule.addDeserializer(
                LocalDateTime.class,
                new LocalDateTimeDeserializer(dateTimeFormatter)
        );

        // 定义日期格式
        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd");
        javaTimeModule.addSerializer(LocalDate.class,
                new LocalDateSerializer(dateFormatter));
        javaTimeModule.addDeserializer(LocalDate.class,
                new LocalDateDeserializer(dateFormatter));

        // 定义时间格式
        DateTimeFormatter timeFormatter =
                DateTimeFormatter.ofPattern("HH:mm:ss");
        javaTimeModule.addSerializer(LocalDate.class,
                new LocalDateSerializer(timeFormatter));
        javaTimeModule.addDeserializer(LocalDate.class,
                new LocalDateDeserializer(timeFormatter));

        // 初始化
        objectMapper =
                JsonMapper.builder().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                        .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
                        .configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false)
                        .configure(DeserializationFeature.FAIL_ON_INVALID_SUBTYPE, false)
                        .configure(SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS, false)
                        .configure(MapperFeature.USE_ANNOTATIONS, true)
                        .addModule(javaTimeModule)
                        .addModule(new SimpleModule())
                        .defaultDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"))
                        // todo: 时间格式等等常量需要定义，不然这些常量不知道是啥含义
//                        .serializationInclusion(JsonInclude.Include.NON_NULL)
                        .build();
    }


    /**
     * 将对象转换为Json字符串
     * @param obj   要转换的对象，不允许为null
     * @return      返回对象转换后的Json字符串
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
     * @param obj   要转换的对象, 不允许为null
     * @return      返回对象转换后的Json字符串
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
            log.warn("Object Parse to String(Pretty) Fail!");
            throw new JsonConvertException("Object Parse to String(Pretty) Fail!", e);
        }
    }

    /**
     * 把Json格式字符串转换为对象
     * @param jsonStr   Json格式字符串，不允许为null，长度为不能为0
     * @param clazz     目标类型Class对象，不允许为null
     * @return          返回目标类型的对象
     * @param <T>       目标类型
     * @throws JsonConvertException 当字符串为null或者长度为0，或者clazz参数为null，或者字符串转换为对象失败的时候抛出
     */
    public static <T> T strToObj(String jsonStr, Class<T> clazz) {
        // TODO 字符串的工具类判断空的方法待开发
        if (jsonStr == null || clazz == null || jsonStr.length() == 0) {
            throw new JsonConvertException("strToObj fail, param error.");
        }
        try {
            return clazz.equals(String.class) ? (T)jsonStr :  objectMapper.readValue(jsonStr, clazz);
        } catch (JsonProcessingException e) {
            log.warn("String Parse to Object Fail!");
            throw new JsonConvertException("String Parse to Object Fail!", e);
        }
    }

    /**
     * 把Json格式字符串转换为Map对象
     * @param jsonStr   Json格式字符串，不允许为null，长度为不能为0
     * @param clazz     Map中Value元素类型的class对象，不允许为null
     * @return          返回生成的Map
     * @param <T>       Map中Value的元素类型
     * @throws JsonConvertException 当字符串为null或者长度为0，或者clazz参数为null，或者字符串转换为Map失败的时候抛出
     */
    public static <T> Map<String, T> strToMap(String jsonStr, Class<T> clazz) {
        if (jsonStr == null || clazz == null || jsonStr.length() == 0) {
            throw new JsonConvertException("strToMap fail, param error.");
        }
        try {
            JavaType javaType = objectMapper.getTypeFactory().constructParametricType(LinkedHashMap.class, String.class, clazz);
            return objectMapper.readValue(jsonStr, javaType);
        } catch (JsonProcessingException e) {
            log.warn("String Parse to Map Fail!");
            throw new JsonConvertException("String Parse to Map Fail!", e);
        }
    }

    /**
     * 把Json格式字符串转换为List对象
     * @param jsonStr   Json格式字符串，不允许为null
     * @param clazz     List中元素类型的class对象，不允许为null
     * @return          返回生成的List类型的对象
     * @param <T>       List中元素类型, 比如: Integer类型
     * @throws JsonConvertException 当字符串为null或者长度为0，或者clazz参数为null，或者字符串转换为List失败的时候抛出
     */
    public static <T> List<T> strToList(String jsonStr, Class<T> clazz) {
        if (jsonStr == null || clazz == null || jsonStr.length() == 0) {
            throw new JsonConvertException("strToList fail, param error.");
        }
        try {
            JavaType javaType = objectMapper.getTypeFactory().constructParametricType(List.class, clazz);
            return objectMapper.readValue(jsonStr, javaType);
        } catch (JsonProcessingException e) {
            log.warn("String Parse to List Fail!");
            throw new JsonConvertException("String Parse to List Fail!", e);
        }
    }

    /**
     * 将字符串转换为对象
     * @param jsonStr   Json格式字符串,不允许为null，长度为不能为0
     * @param typeReference TypeReference<T>对象, 不允许为null
     * @return          返回转换后的对象
     * @param <T>       目标类型
     * @throws JsonConvertException 当字符串为null或者长度为0，或者clazz参数为null，或者字符串转换为对象失败的时候抛出
     */
    public static <T> T strToObj(String jsonStr, TypeReference<T> typeReference) {
        if (jsonStr == null || typeReference == null || jsonStr.length() == 0) {
            throw new JsonConvertException("strToObj fail, param error.");
        }
        try {
            return objectMapper.readValue(jsonStr, typeReference);
        } catch (JsonProcessingException e) {
            log.warn("String Parse to Object Fail!");
            throw new JsonConvertException("String Parse to Object Fail!", e);
        }
    }
}


