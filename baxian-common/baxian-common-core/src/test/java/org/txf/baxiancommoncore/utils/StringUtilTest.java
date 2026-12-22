package org.txf.baxiancommoncore.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilTest {

    @Test
    void isMatch() {
        // 测试?通配符
        String pt1 = "/test/?abc";
        String url1 = "/test/habc";
        String url2 = "/test/hhhabc";
        System.out.println(StringUtil.isMatch(pt1, url1));
        System.out.println(StringUtil.isMatch(pt1, url2));

        // 测试*通配符
        String pt2 = "/test/*/abc";
        String url3 = "/test/hhhhhhj/abc";
        String url4 = "/test/hhh/123/abc";
        System.out.println(StringUtil.isMatch(pt2, url3));
        System.out.println(StringUtil.isMatch(pt2, url4));

        // 测试**通配符
        String pt3 = "/test/**/111";
        String url5 = "/test/a/b/c/111";
        String url6 = "/test/a/b/c/111/22";
        System.out.println(StringUtil.isMatch(pt3, url5));
        System.out.println(StringUtil.isMatch(pt3, url6));

    }
}