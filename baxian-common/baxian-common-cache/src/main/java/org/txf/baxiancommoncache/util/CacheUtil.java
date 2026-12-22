package org.txf.baxiancommoncache.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.github.benmanes.caffeine.cache.Cache;
import lombok.extern.slf4j.Slf4j;
import org.txf.baxiancommonredis.service.RedisService;

import java.util.concurrent.TimeUnit;

/**
 * 两级缓存工具类
 */
@Slf4j
public class CacheUtil {
    /**
     * 读取数据
     *
     * @param redisService redis服务
     * @param key 缓存key
     * @param typeReference 模板类型
     * @param caffeineCache 本地缓存服务
     * @return 缓存信息
     * @param <T> 缓存类型
     */

    public static <T> T getL2Cache(RedisService redisService, Cache<String, Object> caffeineCache,
                                   String key,
                                   TypeReference<T> typeReference) {
        // 查一级缓存
        T res = (T)caffeineCache.getIfPresent(key);
        if (res != null) {
            log.info("从一级缓存中获得数据，数据：{}", res.toString());
            return res;
        }
        // 查二级缓存
        res = redisService.getCacheObject(key, typeReference);
        if (res != null) {
            // 设置一级缓存
            log.info("从二级缓存中获取数据成功, 数据：{}", res.toString());
            caffeineCache.put(key, res);
            return res;
        }
        return null;
    }

    /**
     * 设置两级缓存
     *
     * @param redisService redis服务
     * @param key 缓存key
     * @param value 缓存对象值
     * @param caffeineCache 本地缓存信息
     * @param timeout 超时时间
     * @param timeUnit 超时单位
     * @param <T> 对象类型
     */

    public static <T> void setL2Cache(RedisService redisService,
                                      Cache<String, Object> caffeineCache, String key,
                                      T value, long timeout, TimeUnit timeUnit) {
        caffeineCache.put(key, value);
        redisService.setCacheObject(key, value, timeout, timeUnit);
    }
}
