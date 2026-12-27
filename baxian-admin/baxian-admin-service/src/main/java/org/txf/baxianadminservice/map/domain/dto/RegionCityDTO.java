package org.txf.baxianadminservice.map.domain.dto;

import lombok.Data;

@Data
public class RegionCityDTO {
    /**
     * 城市id
     */
    private Long id;

    /**
     * 城市名字
     */
    private String name;

    /**
     * 全名
     */
    private String fullName;
}
