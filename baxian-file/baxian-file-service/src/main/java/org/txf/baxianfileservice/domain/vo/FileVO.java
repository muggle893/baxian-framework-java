package org.txf.baxianfileservice.domain.vo;

import lombok.Data;

/**
 * controller层返回给前端的文件视图类
 */
@Data
public class FileVO {
    /**
     * 文件的url
     */
    private String url;

    /**
     * 文件的名字
     */
    private String name;

    /**
     * 文件完整路径
     */
    private String key;
}
