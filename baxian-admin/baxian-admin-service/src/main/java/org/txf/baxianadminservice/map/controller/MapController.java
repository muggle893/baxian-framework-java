package org.txf.baxianadminservice.map.controller;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;
import org.txf.baxianadminapi.api.MapFeignClient;
import org.txf.baxianadminapi.domain.dto.LocationReqDTO;
import org.txf.baxianadminapi.domain.dto.PlaceSearchReqDTO;
import org.txf.baxianadminapi.domain.vo.BasePageVO;
import org.txf.baxianadminapi.domain.vo.RegionCityVO;
import org.txf.baxianadminapi.domain.vo.RegionVO;
import org.txf.baxianadminapi.domain.vo.SearchPoiVO;
import org.txf.baxianadminservice.map.domain.dto.BasePageDTO;
import org.txf.baxianadminservice.map.domain.dto.RegionCityDTO;
import org.txf.baxianadminservice.map.domain.dto.RegionDTO;
import org.txf.baxianadminservice.map.domain.dto.SearchPoiDTO;
import org.txf.baxianadminservice.map.service.IMapService;
import org.txf.baxiancommoncore.utils.BeanCopyUtil;
import org.txf.baxiancommondomain.domain.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@RestController
@Validated
public class MapController implements MapFeignClient {
    @Autowired
    IMapService mapService;

    @Override
    public R<RegionCityVO> locateCityByLocation(LocationReqDTO location) {
        RegionCityDTO regionCityDTO = mapService.getCityByLocation(location);
        RegionCityVO result = new RegionCityVO();
        BeanUtils.copyProperties(regionCityDTO,result);
        return R.ok(result);
    }

    @Override
    public R<BasePageVO<SearchPoiVO>> searchSuggestOnMap(PlaceSearchReqDTO placeSearchDTO) {
        BasePageDTO<SearchPoiDTO> basePageListDTO =
                mapService.searchSuggestOnMap(placeSearchDTO);

        BasePageVO<SearchPoiVO> result = new BasePageVO<>();

        BeanUtils.copyProperties(basePageListDTO,result);
        return R.ok(result);
    }

    /**
     * 获取热门城市列表
     * @return
     */
    @Override
    public R<List<RegionVO>> getHotCityList() {
        List<RegionDTO> hotCities = mapService.getHotCityList();
        List<RegionVO> vos =  BeanCopyUtil.copyListProperties(hotCities, RegionVO::new);
        return R.ok(vos);
    }

    /**
     * 获取城市列表
     * @return
     */
    public R<List<RegionVO>> getCityList() {
        // 1 从数据库中查询全部的城市列表然后返回
        List<RegionDTO> cityList = mapService.getCityList();

        // 2 把DTO对象转换为VO对象
        List<RegionVO> regionVOList = new ArrayList<>();
        cityList.forEach(regionDTO -> {
            RegionVO regionVO = new RegionVO();
            BeanUtils.copyProperties(regionDTO, regionVO);
            regionVOList.add(regionVO);
        });

        // 3 返回组装好的对象
        return R.ok(regionVOList);
    }

    @Override
    public R<Map<String, List<RegionVO>>> getCityPylist() {
        Map<String, List<RegionDTO>> cityPylist = mapService.getCityPylist();
        Map<String, List<RegionVO>> res = new TreeMap<>();
        for (Map.Entry<String, List<RegionDTO>> entry : cityPylist.entrySet()) {
            List<RegionDTO> regionDTOList = entry.getValue();
            List<RegionVO> regionVOList = BeanCopyUtil.copyListProperties(regionDTOList, RegionVO::new);
            res.put(entry.getKey(), regionVOList);
        }
        return R.ok(res);
    }

    /**
     * 获取子区域信息
     * @param parentId  父区域id
     * @return
     */
    @Override
    public R<List<RegionVO>> getRegionChild(Long parentId) {
        List<RegionDTO> regionChild = mapService.getRegionChild(parentId);
        List<RegionVO> regionVOList = BeanCopyUtil.copyListProperties(regionChild, RegionVO::new);
        return R.ok(regionVOList);
    }
}
