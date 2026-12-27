package org.txf.baxianadminapi.domain.vo;

import lombok.Data;

@Data
public class SearchPoiVO {
    /**
     * 地点名称
     */
    private String title;

    /**
     * 详细的地址
     */
    private String address;

    /**
     * 经度
     */
    private Double longitude;

    /**
     * 纬度
     */
    private Double latitude;
}
