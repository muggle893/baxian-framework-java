package org.txf.baxianadminapi.domain.vo;

import lombok.Data;

/**
 * 经纬度获取的城市信息视图对象
 */
@Data
public class RegionCityVO {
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
