package org.txf.baxianadminapi.domain.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 根据经纬度获取城市信息的数据传输对象
 */
@Data
public class LocationReqDTO {
    /**
     * 纬度
     */
    @NotNull(message = "经度不能为空")
    private Double lng;

    /**
     * 经度
     */
    @NotNull(message = "纬度不能为空")
    private Double lat;
}
