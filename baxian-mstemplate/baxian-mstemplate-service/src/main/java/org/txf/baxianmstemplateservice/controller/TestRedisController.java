package org.txf.baxianmstemplateservice.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.txf.baxiancommonredis.service.RedisService;
import org.txf.baxianmstemplateservice.bean.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController()
@RequestMapping("/test/redis")
@Slf4j
public class TestRedisController {
    @Autowired
    private RedisService redisService;
    @RequestMapping("/t1")
    public void test1() {
        User user = new User("zhangsan", 18);
        redisService.setCacheObject("user:1", user);
    }

    @RequestMapping("/t2")
    public void test2() {
        User user = new User("zhangsan", 18);
        redisService.setCacheObject("user:1", user);
        User cacheObject = redisService.getCacheObject("user:1", User.class);
        log.info(cacheObject.toString());
        redisService.removeKey("user:1");
    }


    @RequestMapping("/t3")
    public void test3() {
        User user = new User("zhangsan", 18);
        redisService.setCacheObject("user:1", user, 30L, TimeUnit.SECONDS);
    }

    // 测试复杂类型
    @RequestMapping("/t4")
    public void test4() {
        User user = new User("zhangsan", 18);
        List<Map<String, User>> list = new ArrayList<>();
        Map<String, User> map = new HashMap<>();
        map.put("zhangsan", user);
        list.add(map);
        redisService.setCacheObject("user:1", list, 60L, TimeUnit.SECONDS);

    }

    @RequestMapping("/t5")
    public void test5() {
        List<Map<String, User>> cacheObject = redisService.getCacheObject("user:1", new TypeReference<List<Map<String, User>>>() {
        });
        log.info(cacheObject.toString());
    }
}
