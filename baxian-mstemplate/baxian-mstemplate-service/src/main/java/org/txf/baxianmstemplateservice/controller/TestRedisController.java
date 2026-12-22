package org.txf.baxianmstemplateservice.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.txf.baxiancommonredis.service.RedisService;
import org.txf.baxianmstemplateservice.bean.User;

import java.util.*;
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

    // ****************************测试set的操作**********************************************
    // 添加多个元素到set中
    @RequestMapping("/set/add")
    public void testSetAdd() {
        User u1 = new User("zhangsan", 18);
        User u2 = new User("lisi", 22);
        redisService.addMember("set:user:s1", u1, u2);
    }

    // 从set删除多个元素
    @RequestMapping("/set/del")
    public void testSetDel() {
        User u1 = new User("zhangsan", 18);
        User u2 = new User("lisi", 22);
        redisService.deleteMember("set:user:s1", u1, u2);
    }

    // 获取set的全部元素
    @RequestMapping("/set/get")
    public void testSetGetall() {
        Set<User> cacheSet = redisService.getCacheSet("set:user:s1", new TypeReference<Set<User>>() {
        });
        log.info("cacheSet: {}", cacheSet);
    }

    // ****************************测试zset的操作**********************************************
    // 测试zset的add操作
    @RequestMapping("/zset/add")
    public void testZsetAdd() {
        redisService.addMemberZSet("zset:user:z1", new User("zhangsan", 18), 100);
        redisService.addMemberZSet("zset:user:z1", new User("lisi", 22), 99);
    }

    // 测试zset删除一个元素
    @RequestMapping("/zset/del")
    public void testZsetDel() {
        redisService.delMemberZSet("zset:user:z1", new User("zhangsan", 18));
    }

    // 测试zset按照排序分值删除
    @RequestMapping("/zset/del2")
    public void testZsetDelByScore() {
        redisService.removeZSetByScore("zset:user:z1", 99, 101);
    }

    // 测试zset获取所有元素
    @RequestMapping("/zset/get")
    public void testZsetGetall() {
        Set<User> cacheZSet = redisService.getCacheZSet("zset:user:z1", new TypeReference<LinkedHashSet<User>>() {
        });
        log.info("cacheZSet: {}", cacheZSet);
    }

    // 测试zset获取所有元素，根据分数降序
    @RequestMapping("/zset/get2")
    public void testZsetGetall2() {
        Set<User> cacheZSetDesc = redisService.getCacheZSetDesc("zset:user:z1", new TypeReference<LinkedHashSet<User>>() {
        });
        log.info("cacheZSetDesc: {}", cacheZSetDesc);
    }

    // ****************************测试hash的操作**********************************************
    @RequestMapping("/hash/add")
    public void testHashAdd() {
        Map<String, String> map = new HashMap<>();
        map.put("1001", "zhangsan");
        map.put("1002", "lisi");
        map.put("1003", "wangwu");
        redisService.setCacheMap("hash:user:h1", map);
    }

    // 测试添加一个field-value
    @RequestMapping("/hash/add2")
    public void testHashAdd2() {
        redisService.setCacheMapValue("hash:user:h1", "1001", "abc");
    }

    // 删除hash表中的某一个field
    @RequestMapping("/hash/del")
    public void testHashDel() {
        redisService.deleteCacheMapValue("hash:user:h1", "1001");
    }

    // 获取hash表的全部元素
    @RequestMapping("/hash/get")
    public void testHashGetAll() {
        Map<String, String> cacheMap = redisService.getCacheMap("hash:user:h1", new TypeReference<Map<String, String>>() {
        });
        log.info("cacheMap: {}", cacheMap);
    }

    // 获取hash表的单个元素
    @RequestMapping("/hash/get2")
    public void testHashGet2() {
        Object cacheMapValue = redisService.getCacheMapValue("hash:user:h1", "1001");
        log.info("cacheMapValue: {}", cacheMapValue);
    }

    // 获取hash表的多个元素
    @RequestMapping("/hash/get3")
    public void testHashGet3() {
        List<String> multiCacheMapValue = redisService.getMultiCacheMapValue("hash:user:h1", List.of("1002", "1003"), new TypeReference<List<String>>() {
        });
        log.info("multiCacheMapValue: {}", multiCacheMapValue);
    }

    /***************************测试redis基本操作*********************************/
    @RequestMapping("/base/data")
    public void prepareBaseData() {
        redisService.setCacheObject("key1", "value1");
        redisService.setCacheObject("key2", "value2");
        redisService.setCacheObject("key3", "value3");
    }

    // 测试key的过期时间
    @RequestMapping("/base/exp1")
    public void testKeyExpire() {
        // 设置过期时间单位为秒
        redisService.expire("key1", 3600);
        // 设置过期时间单位为分钟
        redisService.expire("key2", 120, TimeUnit.MINUTES);
    }

    // 获取key的过期时间
    @RequestMapping("/base/exp2")
    public void testGetExpire() {
        long times = redisService.getExpire("key1");
        log.info("times: {}", times);
    }

    // 获取对应模式的key，这个模式要了解一下
    @RequestMapping("/base/keys")
    public void testGetKey() {
        String pattern = "key*";
        Collection<String> keys = redisService.keys(pattern);
        keys.forEach(System.out::println);
    }

    // 测试key是否存在
    @RequestMapping("/base/hsk")
    public void testKeyExist() {
        Boolean key1 = redisService.hasKey("key1");
        System.out.println(key1);
    }

    // 测试重命名
    @RequestMapping("/base/rename")
    public void testKeyRename() {
        redisService.renameKey("key3", "key3rename");
    }

    // 测试删除单个key和多个key
    @RequestMapping("/base/delk")
    public void testKeyDel() {
        redisService.deleteObject("key1");
    }

    @RequestMapping("/base/delk2")
    public void testKeyDel2() {
        List<String> keys = List.of("key2", "key3");
        boolean b = redisService.deleteObject(keys);
        System.out.println(b);
    }

    // ***************************手搓分布式锁****************************************
    // 手搓完之后用redison的看门狗机制
    @RequestMapping("/lock")
    public void testDelStore() {
        String lockName = "lock";
        String uuid = UUID.randomUUID().toString();
        // 1.上锁
        redisService.setCacheObjectIfAbsent(lockName, uuid, 60L, TimeUnit.SECONDS);

        // 2.执行代码逻辑
        try {
            int store = Integer.valueOf(redisService.getCacheObject("store", String.class));
            store--;
            redisService.setCacheObject("store", String.valueOf(store));
        } catch (Exception e) {

        } finally {
            // 释放锁（发生异常的时候也要释放锁）, 因为涉及到多个redis操作，
            // 这里用lua脚本把多个操作变为原子性
            if (uuid.equals(redisService.getCacheObject("lock", String.class))) {
                redisService.deleteObject(lockName);
            }
        }

    }
}
