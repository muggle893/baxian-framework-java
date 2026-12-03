package org.txf.baxiancommoncore.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class JsonUtilTest {
    record User(int id, String name){

    }

    @Test
    void objToStr() {
        // 正常情况测试
        User u = new User(1, "zhangsan");
        String s = JsonUtil.objToStr(u);
        System.out.println(s);

        // 其他情况测试
        JsonUtil.objToStr(null);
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