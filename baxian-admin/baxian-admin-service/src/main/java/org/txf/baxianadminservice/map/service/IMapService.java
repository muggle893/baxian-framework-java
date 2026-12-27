package org.txf.baxianadminservice.map.service;

import org.txf.baxianadminapi.domain.dto.LocationReqDTO;
import org.txf.baxianadminapi.domain.dto.PlaceSearchReqDTO;
import org.txf.baxianadminservice.map.domain.dto.BasePageDTO;
import org.txf.baxianadminservice.map.domain.dto.RegionCityDTO;
import org.txf.baxianadminservice.map.domain.dto.RegionDTO;
import org.txf.baxianadminservice.map.domain.dto.SearchPoiDTO;

import java.util.List;
import java.util.Map;

/**
 * 地图服务的接口类
 */
public interface IMapService {


    /**
     * 获取城市列表接口
     * @return
     */
    List<RegionDTO> getCityList();

    /**
     * 获取按照A-Z分开的城市列表信息
     */
    Map<String, List<RegionDTO>> getCityPylist();

    /**
     * 获取子区域
     * @param parentId  父级区域id
     * @return
     */
    List<RegionDTO> getRegionChild(Long parentId);

    /**
     * 获取热门城市
     * @return
     */
    List<RegionDTO> getHotCityList();

    /**
     * 搜索关键词
     * @param placeSearchDTO
     * @return
     */
    BasePageDTO<SearchPoiDTO> searchSuggestOnMap(PlaceSearchReqDTO placeSearchDTO);

    /**
     * 根据经纬度获取城市信息
     * @param location
     * @return
     */
    RegionCityDTO getCityByLocation(LocationReqDTO location);
}
