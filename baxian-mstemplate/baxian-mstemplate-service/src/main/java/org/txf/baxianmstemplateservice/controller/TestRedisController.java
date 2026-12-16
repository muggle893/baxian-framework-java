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

    // 测试list类型的添加全部元素操作
    @RequestMapping("/list/add")
    public void testListAdd1() {
        User u1 = new User("zhangsan", 18);
        User u2 = new User("lisi", 22);
        List<User> list = new ArrayList<>();
        list.add(u1);
        list.add(u2);
        redisService.setCacheList("list:user:l1", list);
    }

    // 测试list类型从左边添加元素
    @RequestMapping("/list/add2")
    public void testListAdd2() {
        User user = new User("jack", 30);
        redisService.leftPushForList("list:user:l1", user);
    }

    // 测试list类型从右边添加元素
    @RequestMapping("/list/add3")
    public void testListAdd3() {
        User user = new User("wangwu", 23);
        redisService.rightPushForList("list:user:l1", user);
    }

    // 测试list类型，查询key对应的list
    @RequestMapping("/list/get1")
    public void testListGetAll() {
        List<User> cacheList1 = redisService.getCacheList("list:user:l1", User.class);
        log.info("cacheList1: {}", cacheList1);
        List<User> cacheList2 = redisService.getCacheList("list:user:l1", new TypeReference<List<User>>() {
        });
        log.info("cacheList2: {}", cacheList2);
    }

    // 测试list类型，查询key对应的list，范围查询
    @RequestMapping("/list/get2")
    public void testListGetRange() {
        List<User> cacheListByRange = redisService.getCacheListByRange("list:user:l1", 0, -1, User.class);
        log.info("cacheListByRange: {}", cacheListByRange);
        List<User> cacheListByRange2 = redisService.getCacheListByRange("list:user:l1", 0, 1, new TypeReference<List<User>>() {});
        log.info("cacheListByRange2: {}", cacheListByRange2);
    }

    // 测试list类型的修改操作
    @RequestMapping("/list/mod")
    public void testListModify() {
        redisService.setElementAtIndex("list:user:l1", 0, new User("abc", 123));
    }

    // 测试list类型的左边删除操作
    @RequestMapping("/list/del1")
    public void testListDel1() {
        redisService.leftPopForList("list:user:l1");
    }

    // 测试list类型的右边删除操作
    @RequestMapping("/list/del2")
    public void testListDel2() {
        redisService.rightPopForList("list:user:l1");
    }

    // 删除第一个出现的元素
    @RequestMapping("/list/del3")
    public void testListDel3() {
        redisService.removeForList("list:user:l1", new User("lisi", 22));
    }

    // 删除list中全部的指定元素
    @RequestMapping("/list/del4")
    public void testListDel4() {
        redisService.removeAllForList("list:user:l1", new User("zhangsan", 18));
    }

    // 测试list类型的删除全部元素操作
    @RequestMapping("/list/del5")
    public void testListDel5() {
        redisService.removeForAllList("list:user:l1");
    }
}
