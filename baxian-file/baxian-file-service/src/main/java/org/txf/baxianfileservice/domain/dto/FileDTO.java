package org.txf.baxianfileservice.domain.dto;

import lombok.Data;

/**
 * service层传递文件返回值的类
 */
@Data
public class FileDTO {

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
