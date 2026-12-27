package org.txf.baxianadminapi.domain.vo;

import lombok.Data;

import java.util.List;

@Data
public class BasePageVO<T> {
    /**
     * 记录数
     */
    private Integer totals;

    /**
     * 总页数
     */
    private Integer totalPages;

    /**
     * 查询到的记录列表
     */
    private List<T> list;

}
