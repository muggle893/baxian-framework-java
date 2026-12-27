package org.txf.baxianadminservice.map.domain.dto;

import lombok.Data;

import java.util.List;

@Data
public class BasePageDTO<T> {
    /**
     * 总记录数
     */
    private Integer totals;

    /**
     * 总页数
     */
    private Integer totalPages;

    /**
     * 记录列表
     */
    private List<T> list;
}
