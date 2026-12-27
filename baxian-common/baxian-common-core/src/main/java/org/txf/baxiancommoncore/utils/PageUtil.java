package org.txf.baxiancommoncore.utils;

/**
 * 分页相关的工具类
 */
public class PageUtil {
    /**
     * 获取总页数
     * @param total 总记录数
     * @param pageSize  页面大小
     * @return
     */
    public static int getTotalPages(int total, int pageSize) {
        // 总记录数除以页面大小然后向上取整
        return (int)Math.ceil(1.0 * total / pageSize);
    }
}
