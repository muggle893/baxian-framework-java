package org.txf.baxianadminservice.map.domain.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 城市列表查询接口传输对象
 */
@Data
public class RegionDTO {

    /**
     * 行政区划主键 ID
     */
    private Long  id;

    /**
     * 行政区划名称，例如：广州
     */
    private String name;

    /**
     * 行政区划全称，例如：广州市
     */
    private String fullName;

    /**
     * 父级行政区划 ID，顶级行政区划为 0
     */
    private Long  parentId;

    /**
     * 行政区划名称的拼音，例如：guangzhou
     */
    private String pinyin;

    /**
     * 行政区划级别：1-省级，2-市级，3-区县级
     */
    private String level;

    /**
     * 行政区划中心点经度
     */
    private BigDecimal longitude;

    /**
     * 行政区划中心点纬度
     */
    private BigDecimal latitude;
}
