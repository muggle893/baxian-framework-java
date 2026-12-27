package org.txf.baxianadminservice.map.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.github.benmanes.caffeine.cache.Cache;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.txf.baxianadminapi.domain.dto.LocationReqDTO;
import org.txf.baxianadminapi.domain.dto.PlaceSearchReqDTO;
import org.txf.baxianadminservice.map.constant.MapConstants;
import org.txf.baxianadminservice.map.domain.dto.*;
import org.txf.baxianadminservice.map.domain.entity.Region;
import org.txf.baxianadminservice.map.mapper.RegionMapper;
import org.txf.baxianadminservice.map.service.IMapService;
import org.txf.baxianadminservice.map.service.IQQMapService;
import org.txf.baxiancommoncache.util.CacheUtil;
import org.txf.baxiancommoncore.utils.BeanCopyUtil;
import org.txf.baxiancommoncore.utils.PageUtil;
import org.txf.baxiancommonredis.service.RedisService;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 地图服务实现类
 */
@Service
public class MapServiceImpl implements IMapService {

    @Autowired
    IQQMapService qqMapService;


    /**
     * 根据经纬度来定位城市
     * @param location 经纬度信息
     * @return 城市信息
     */
    @Override
    public RegionCityDTO getCityByLocation(LocationReqDTO location) {
        // 1 构建查询腾讯位置服务的⼊参
        LocationDTO locationDTO = new LocationDTO();
        BeanUtils.copyProperties(location, locationDTO);
        RegionCityDTO result = new RegionCityDTO();


        // 2 调⽤腾讯位置服务接⼝
        GeoResultDTO geoResultDTO =
                qqMapService.getQQMapDistrictByLonLat(locationDTO);
        if (geoResultDTO != null && geoResultDTO.getResult() != null &&
                geoResultDTO.getResult().getAd_info() != null) {
            String cityName = geoResultDTO.getResult().getAd_info().getCity();

            // 3 查缓存
            List<RegionDTO> cache = CacheUtil.getL2Cache(redisService, caffeineCache,
                    MapConstants.MAP_CITY_KEY, new TypeReference<List<RegionDTO>>() {});
            for (RegionDTO sysRegionDTO: cache) {
                if (sysRegionDTO.getFullName().equals(cityName)) {
                    BeanUtils.copyProperties(sysRegionDTO, result);
                    return result;
                }
            }
        }
        return result;
    }

    /**
     * 根据地点搜索
     * @param placeSearchDTO 搜索条件
     * @return 搜索结果
     */
    @Override
    public BasePageDTO<SearchPoiDTO> searchSuggestOnMap(PlaceSearchReqDTO placeSearchDTO) {
        // 1 构建查询腾讯位置服务的⼊参
        SuggestSearchDTO suggestSearchDTO = new SuggestSearchDTO();
        BeanUtils.copyProperties(placeSearchDTO, suggestSearchDTO);
        suggestSearchDTO.setPageIndex(placeSearchDTO.getPageNo());
        suggestSearchDTO.setId(String.valueOf(placeSearchDTO.getId()));


        // 2 调⽤地图位置查询接⼝
        PoiListDTO poiListDTO =
                qqMapService.searchQQMapPlaceByRegion(suggestSearchDTO);


        // 3 做结果对象转换
        List<PoiDTO> poiDTOList = poiListDTO.getData();
        BasePageDTO<SearchPoiDTO> result = new BasePageDTO<>();
        result.setTotals(poiListDTO.getCount());
        result.setTotalPages(PageUtil.getTotalPages(result.getTotals(),
                placeSearchDTO.getPageSize()));
        List<SearchPoiDTO> pageRes = new ArrayList<>();
        for (PoiDTO poiDTO : poiDTOList) {
            SearchPoiDTO searchPoiDTO = new SearchPoiDTO();
            BeanUtils.copyProperties(poiDTO, searchPoiDTO);
            searchPoiDTO.setLongitude(poiDTO.getLocation().getLng());
            searchPoiDTO.setLatitude(poiDTO.getLocation().getLat());
            pageRes.add(searchPoiDTO);
        }
        result.setList(pageRes);
        return result;
    }

    @Autowired
    private RegionMapper regionMapper;

    @Autowired
    private RedisService redisService;

    @Autowired
    private Cache<String, Object> caffeineCache;

    @Override
    public List<RegionDTO> getHotCityList() {
        // 1 从缓存中查找热门城市列表
        List<RegionDTO> cites = CacheUtil.getL2Cache(redisService, caffeineCache,
                MapConstants.HOT_CITY_KEY, new TypeReference<List<RegionDTO>>() {
        });
        if (cites != null) {
            return cites;
        }

        // 2 找不到的话从数据库中找
        // TODO: 把热门城市的列表硬编码改成配置文件的形式
        Set<Long> ids = Set.of(1L, 9L, 234L, 236L);
        List<Region> regions = regionMapper.selectRegionList();
        regions = regions.stream()
                .filter(region -> ids.contains(region.getId()))
                .collect(Collectors.toList());


        // 3 转换Bean类型
        cites = BeanCopyUtil.copyListProperties(regions, RegionDTO::new);

        // 4 存到缓存中
        CacheUtil.setL2Cache(redisService, caffeineCache,MapConstants.HOT_CITY_KEY, cites, 120L, TimeUnit.MINUTES);

        return cites;
    }

    @Override
    public List<RegionDTO> getRegionChild(Long parentId) {
        String key = MapConstants.REGION_CHILD_KEY_PREFIX + parentId;

        // 1 从缓存中取出父id对应的的子区域信息
        List<RegionDTO> regionDTOS = CacheUtil.getL2Cache(redisService, caffeineCache, key, new TypeReference<List<RegionDTO>>() {
        });
        if (regionDTOS != null) {
            return regionDTOS;
        }

        // 2 缓存中查不到就从数据库中查询

        List<Region> regions = regionMapper.selectRegionList();
        regions = regions.stream()
                .filter(region -> region.getParentId().equals(parentId))
                .collect(Collectors.toList());

        // 3 使用bean拷贝对象工具类转换类型
        regionDTOS = BeanCopyUtil.copyListProperties(regions, RegionDTO::new);

        // 4 把查询到的子区域信息放到缓存中
        CacheUtil.setL2Cache(redisService, caffeineCache, key, regionDTOS, 120L, TimeUnit.MINUTES);

        return regionDTOS;
    }

    @PostConstruct
    public void initData() {
        //  从数据库中查询所有的区域信息
        List<Region> regions = regionMapper.selectRegionList();

        // 设置所有城市列表缓存
        initCityList(regions);

        // 设置按照A-Z的城市列表缓存
        initCityListPinyin(regions);
    }

    private void initCityListPinyin(List<Region> regions) {
        // 遍历所有的区域信息,选出二级城市信息，然后按照首字母归类
        Map<String, List<RegionDTO>> map = new TreeMap<>();
        regions.forEach(region -> {
            if (region.getLevel().equals(MapConstants.REGION_CITY_LEVEL)) {
                // 得到首字母
                String firstLetter = region.getPinyin().substring(0, 1).toUpperCase();
                if (!map.containsKey(firstLetter)) {
                    ArrayList<RegionDTO> regionDTOS = new ArrayList<>();
                    RegionDTO regionDTO = new RegionDTO();
                    BeanUtils.copyProperties(region, regionDTO);
                    regionDTOS.add(regionDTO);
                    map.put(firstLetter, regionDTOS);
                } else {
                    RegionDTO regionDTO = new RegionDTO();
                    BeanUtils.copyProperties(region, regionDTO);
                    map.get(firstLetter).add(regionDTO);
                }
            }
        });

        //  设置二级缓存
        CacheUtil.setL2Cache(redisService, caffeineCache,
                MapConstants.MAP_CITY_PINYIN_KEY, map, 120L, TimeUnit.MINUTES);
    }

    private void initCityList(List<Region> regions) {
        //  找出城市级别的信息
        ArrayList<RegionDTO> regionDTOS = new ArrayList<>();
        regions.forEach(region -> {
            if (region.getLevel().equals(MapConstants.REGION_CITY_LEVEL)) {
                RegionDTO regionDTO = new RegionDTO();
                BeanUtils.copyProperties(region, regionDTO);
                regionDTOS.add(regionDTO);
            }
        });
        //  设置二级缓存
        CacheUtil.setL2Cache(redisService, caffeineCache,
                MapConstants.MAP_CITY_KEY, regionDTOS, 120L, TimeUnit.MINUTES);
    }



    /**
     * 城市查询业务
     * @return
     */
    @Override
    public List<RegionDTO> getCityList() {
        // 直接查缓存
        List<RegionDTO> regionDTOList = CacheUtil.getL2Cache(redisService, caffeineCache, MapConstants.MAP_CITY_KEY, new TypeReference<List<RegionDTO>>() {
        });
        return regionDTOList;
    }

    /**
     * 按A-Z查询城市分类列表
     * @return
     */
    @Override
    public Map<String, List<RegionDTO>> getCityPylist() {
        // 直接从缓存中查询
        Map<String, List<RegionDTO>> map = CacheUtil.getL2Cache(redisService, caffeineCache, MapConstants.MAP_CITY_PINYIN_KEY, new TypeReference<Map<String, List<RegionDTO>>>() {
        });
        return map;
    }
}
