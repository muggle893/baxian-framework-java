package org.txf.baxiancommoncore.utils;

import org.apache.commons.lang3.StringUtils;
import org.springframework.util.AntPathMatcher;

import java.util.List;

public class StringUtil {
    /**
     * 判断url是否与规则匹配
     *
     * 匹配规则：
     * 精确匹配
     * 匹配规则中包含 ? 表⽰任意单个字符;
     * 匹配规则中包含 * 表⽰⼀层路径内的任意字符串，不可跨层级;
     * 匹配规则中包含 ** 表⽰任意层路径的任意字符，可跨层级
     * {变量名}	匹配一个路径片段，并提取变量	比如：/user/{id}
     * {变量名:正则}	使用正则表达式匹配路径片段	比如：/user/{id:[0-9]+}
     * @param pattern 匹配规则
     * @param url 需要匹配的url
     * @return 是否匹配
     */
    public static boolean isMatch(String pattern, String url) {
        if (StringUtils.isEmpty(pattern) || StringUtils.isEmpty(url)) {
            return false;
        }
        AntPathMatcher antPathMatcher = new AntPathMatcher();
        return antPathMatcher.match(pattern, url);
    }


    /**
     * 判断指定字符串是否与指定匹配规则列表中的任意⼀个匹配规则匹配
     *
     * @param str 指定字符串
     * @param patternList 匹配规则链表
     * @return 是否匹配
     */
    public static boolean matches(String str, List<String> patternList) {
        if (StringUtils.isEmpty(str) || patternList == null) {
            return false;
        }
        for (String pattern : patternList) {
            if (!isMatch(pattern, str)) {
                return false;
            }
        }
        return true;
    }
}
