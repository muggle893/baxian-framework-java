package org.txf.baxiancommoncache.config;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

import java.util.concurrent.TimeUnit;

/**
 * 本地缓存配置类
 */
public class CacheConfig {

    /**
     * 初始容量, 表示缓存条目数
     */
    @Value("${caffeine.build.initial-capacity}")
    private Integer initialCapacity;

    /**
     * 最大容量
     */
    @Value("${caffeine.build.maximum-size}")
    private Long maximumSize;

    /**
     * 过期时间, 单位为秒
     */
    @Value("${caffeine.build.expire}")
    private Long expire;

    /**
     * 构造本地缓存对象
     *
     * @return 本地缓存对象
     */
    @Bean
    public Cache<String, Object> caffeineCache() {
        return Caffeine.newBuilder()
                .initialCapacity(initialCapacity)
                .maximumSize(maximumSize)
                .expireAfterWrite(expire, TimeUnit.SECONDS)
                .build();
    }
}
