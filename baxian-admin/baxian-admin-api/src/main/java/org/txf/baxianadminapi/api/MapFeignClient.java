package org.txf.baxianadminapi.api;

import jakarta.validation.constraints.NotNull;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.txf.baxianadminapi.domain.RegionVO;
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
}
