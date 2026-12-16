package org.txf.baxiancommonredis.service;

import com.fasterxml.jackson.core.type.TypeReference;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;
import org.txf.baxiancommoncore.utils.JsonUtil;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class RedisService {
    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 缓存String数据 （将数据转为Json字符串存⼊）
     *
     * @param key 缓存的键值
     * @param value 缓存的值
     * @param <T> 对象类型
     */
    public <T> void setCacheObject(final String key, final T value) {
        redisTemplate.opsForValue().set(key, value);
    }

    /**
     * 缓存String数据，并设置有效时间 （将数据转为Json字符串存⼊）
     * @param key 缓存的键值
     * @param value 缓存的值
     * @param timeout 时间
     * @param timeUnit 时间颗粒度
     * @param <T> 对象类型
     */
    public <T> void setCacheObject(final String key, final T value, final
    Long timeout, final TimeUnit timeUnit) {
        redisTemplate.opsForValue().set(key, value, timeout, timeUnit);
    }

    /**
     * 缓存String数据，如果该键不存在则存储，若已存在则不存储。
     *
     * @param key 缓存的键值
     * @param value 缓存的值
     * @param timeout 时间
     * @param timeUnit 时间颗粒度
     * @param <T> 对象类型
     * @return 是否缓存了对象 如果key已经存在，则返回false，否则返回true
     */
    public <T> Boolean setCacheObjectIfAbsent(final String key, final T
            value, final Long timeout, final TimeUnit timeUnit) {
        return redisTemplate.opsForValue().setIfAbsent(key, value, timeout,
                timeUnit);
    }

    /**
     * 获得缓存的数据（将缓存的数据反序列化为指定类型返回）
     * @param key 缓存键值
     * @param clazz 对应数据的类
     * @return 缓存键值对应的数据
     * @param <T> 对应数据的类型
     */
    public <T> T getCacheObject(final String key, Class<T> clazz) {
        ValueOperations<String, T> operation = redisTemplate.opsForValue();
        T t = operation.get(key);
        if (t == null){
            return null;
        }
        return JsonUtil.strToObj(JsonUtil.objToStr(t), clazz);
    }

    /**
     * 获得缓存的数据 （将缓存的数据反序列化为指定类型返回，⽀持复杂的泛型）
     * @param key 缓存键值
     * @param reference 类型模板
     * @return 缓存键值对应的数据
     * @param <T> 对象类型
     */
    public <T> T getCacheObject(final String key, TypeReference<T> reference) {
        ValueOperations<String, T> operation = redisTemplate.opsForValue();
        T t = operation.get(key);
        if (t == null){
            return null;
        }
        return JsonUtil.strToObj(JsonUtil.objToStr(t), reference);
    }

    public void removeKey(final String key) {
        log.info("删除:{}", key);
        Boolean delete = redisTemplate.delete(key);
        if (delete){
            log.info("删除key成功.");
        } else {
            log.info("删除key失败.");
        }
    }
}
