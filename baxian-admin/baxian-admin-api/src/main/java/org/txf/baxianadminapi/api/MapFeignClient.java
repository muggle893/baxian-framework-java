package org.txf.baxianadminapi.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.txf.baxianadminapi.domain.dto.LocationReqDTO;
import org.txf.baxianadminapi.domain.dto.PlaceSearchReqDTO;
import org.txf.baxianadminapi.domain.vo.BasePageVO;
import org.txf.baxianadminapi.domain.vo.RegionCityVO;
import org.txf.baxianadminapi.domain.vo.RegionVO;
import org.txf.baxianadminapi.domain.vo.SearchPoiVO;
import org.txf.baxiancommondomain.domain.R;

import java.util.List;
import java.util.Map;

@FeignClient(contextId = "mapFeignClient", value = "baxian-admin")
public interface MapFeignClient {
    /**
     * 城市列表查询
     *
     * @return 城市列表信息
     */
    @GetMapping("/map/city_list")
    R<List<RegionVO>> getCityList();

    /**
     * 城市列表查询，按照字母分类，A-Z分类
     * @return
     */
    @GetMapping("/map/city_pinyin_list")
    R<Map<String, List<RegionVO>>> getCityPylist();

    /**
     * 根据父id获取子级区域信息
     * @param parentId
     * @return
     */
    @GetMapping("/map/region_children_list")
    R<List<RegionVO>> getRegionChild(@NotNull @RequestParam("parentId") Long parentId) ;

    /**
     * 获取热门城市列表
     * @return
     */
    @GetMapping("/map/city_hot_list")
    R<List<RegionVO>> getHotCityList();

    /**
     * 根据关键词搜索地点
     * @param placeSearchDTO
     * @return
     */
    @PostMapping("/map/search")
    R<BasePageVO<SearchPoiVO>> searchSuggestOnMap(@Valid @RequestBody PlaceSearchReqDTO placeSearchDTO);


    /**
     * 根据经纬度经纬获取当前的城市
     * @param location
     * @return
     */
    @PostMapping("/map/locate_city_by_location")
    R<RegionCityVO> locateCityByLocation(@Valid @RequestBody LocationReqDTO location);
}
