package org.txf.baxiancommoncore.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


class JsonUtilTest {
    @Test
    void testObjToStr() {
    }

    @Test
    void testObjToStrPretty() {
    }

    @Test
    void testStrToObj() {
    }

    @Test
    void strToMap() {
        Map<String, User> map = new HashMap<>();
        map.put("1001", new User(1001, "zhangsan"));
        map.put("1002", new User(1002, "lisi"));
        String s = JsonUtil.objToStr(map);
        Map<String, User> stringUserMap = JsonUtil.strToMap(s, User.class);
        map.entrySet().stream().forEach(entry -> {
            System.out.println(entry.getValue().toString());
        });
    }

    @Test
    void strToList() {
        List<User> userList = new ArrayList<>();
        User user = new User(1, "zhangsan");
        User user2 = new User(2, "lisi");
        userList.add(user);
        userList.add(user2);
        String jsonStr = JsonUtil.objToStr(userList);
        List<User> users = JsonUtil.strToList(jsonStr, User.class);
        users.forEach(System.out::println);
    }

    @Test
    void testStrToObj1() {
        // 测试复杂对象的json转换
        List<User> userList = new ArrayList<>();
        User user = new User(1, "zhangsan");
        User user2 = new User(2, "lisi");
        userList.add(user);
        userList.add(user2);
        List<List<User>> li = new ArrayList<>();
        li.add(userList);
        li.add(new ArrayList<>(userList));
        String jsonStr = JsonUtil.objToStr(li);
        List<List<User>> lists = JsonUtil.strToObj(jsonStr, new TypeReference<List<List<User>>>() {
        });
        lists.forEach(System.out::println);
    }

    record User(int id, String name){

    }

    @Test
    void objToStr() {
        List<User> userList = new ArrayList<>();
        User user = new User(1, "zhangsan");
        User user2 = new User(2, "lisi");
        userList.add(user);
        userList.add(user2);
        System.out.println(JsonUtil.objToStr(userList));
    }

    @Test
    void objToStrPretty() {
        User u = new User(2, "lisi");
        String s1 = JsonUtil.objToStrPretty(u);
        System.out.println(s1);
    }

    @Test
    void strToObj() {
        String str = "{\"id\":1,\"name\":\"zhangsan\"}";
        User user = JsonUtil.strToObj(str, User.class);
        System.out.println(user);

        // 其他情况测试
        JsonUtil.strToObj(null, User.class);
    }
}