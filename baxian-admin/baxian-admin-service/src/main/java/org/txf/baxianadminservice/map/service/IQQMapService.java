package org.txf.baxianadminservice.map.service;

import org.txf.baxianadminservice.map.domain.dto.GeoResultDTO;
import org.txf.baxianadminservice.map.domain.dto.LocationDTO;
import org.txf.baxianadminservice.map.domain.dto.PoiListDTO;
import org.txf.baxianadminservice.map.domain.dto.SuggestSearchDTO;

public interface IQQMapService {

    /**
     * 地图搜索信息
     * @param suggestSearchDTO 搜索条件
     * @return 搜索结果
     */
    PoiListDTO searchQQMapPlaceByRegion(SuggestSearchDTO suggestSearchDTO);


    /**
     * 根据经纬度获取区划信息
     *
     * @param locationDTO 位置信息
     * @return 区划信息
     */
    GeoResultDTO getQQMapDistrictByLonLat(LocationDTO locationDTO);
}
