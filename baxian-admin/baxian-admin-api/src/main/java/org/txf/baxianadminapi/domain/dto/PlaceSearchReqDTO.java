package org.txf.baxianadminapi.domain.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PlaceSearchReqDTO {
    /**
     * 页码
     */
    @NotNull(message = "页码不能为空")
    private Integer pageNo;

    /**
     * 页面大小
     */
    @NotNull(message = "页面大小不能为空")
    private Integer pageSize;

    /**
     * 搜索的关键词
     */
    @NotNull
    @NotNull(message = "搜索的关键词不能为空")
    private String keyword;


    @NotNull
    @NotNull(message = "行政区id编码不能为空")
    private Integer id;
}
