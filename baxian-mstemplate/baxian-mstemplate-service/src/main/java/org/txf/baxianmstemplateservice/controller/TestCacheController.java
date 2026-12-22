package org.txf.baxianmstemplateservice.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.github.benmanes.caffeine.cache.Cache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.txf.baxiancommoncache.util.CacheUtil;
import org.txf.baxiancommondomain.domain.R;
import org.txf.baxiancommonredis.service.RedisService;
import org.txf.baxianmstemplateservice.bean.User;

import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/test/cache")
public class TestCacheController {
    @Autowired
    private RedisService redisService;
    @Autowired
    private Cache<String, Object> caffeineCache;

    // 测试是否能正常使用cache工具类
    @RequestMapping("/t1")
    public R<Void> testCache() {
        CacheUtil.setL2Cache(redisService, caffeineCache, "c:test:name", new User("zhangsan", 11), 60, TimeUnit.SECONDS);
        return R.ok();
    }

    // 测试从一级缓存中取
    // 测试从二级缓存中取
    @RequestMapping("/t2")
    public R<User> testGetFromL1() {
        User user = CacheUtil.getL2Cache(redisService, caffeineCache, "c:test:name", new TypeReference<User>() {
        });
        return R.ok(user);
    }

    // 测试从缓存中取不到去数据库取的情况
    @RequestMapping("/t3")
    public R<User> testGetFromDB() {
        User lisi = new User("lisi", 22);
        // 设置两级缓存
        CacheUtil.setL2Cache(redisService, caffeineCache, "c:test:name", lisi, 60, TimeUnit.SECONDS);
        return R.ok(lisi);
    }

}
