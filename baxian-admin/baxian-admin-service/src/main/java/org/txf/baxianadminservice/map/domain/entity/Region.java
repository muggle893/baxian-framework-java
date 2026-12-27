package org.txf.baxianadminservice.map.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 行政区划实体类，对应数据库 sys_region 表。
 */
@Data
@TableName("sys_region")
public class Region {

    /**
     * 主键 ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 行政区划编码
     */
    private String code;

    /**
     * 父级行政区划 ID
     */
    private Long parentId;

    /**
     * 父级行政区划编码
     */
    private String parentCode;

    /**
     * 行政区划名称
     */
    private String name;

    /**
     * 行政区划全称
     */
    private String fullName;

    /**
     * 行政区划名称的拼音
     */
    private String pinyin;

    /**
     * 行政区划级别：1-省级，2-市级，3-区县级
     */
    private String level;

    /**
     * 经度
     */
    private BigDecimal longitude;

    /**
     * 纬度
     */
    private BigDecimal latitude;
}