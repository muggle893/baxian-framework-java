package org.txf.baxianadminservice.map.domain.dto;

import lombok.Data;

@Data
public class SearchPoiDTO {

    /**
     * poi地点的名称
     */
    private String title;

    /**
     * 地址
     */
    private String address;


    /**
     * 纬度
     */
    private Double longitude;

    /**
     * 经度
     */
    private Double latitude;
}
