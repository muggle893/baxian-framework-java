package org.txf.baxianadminservice.map.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.github.benmanes.caffeine.cache.Cache;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.txf.baxianadminservice.map.constant.MapConstants;
import org.txf.baxianadminservice.map.domain.dto.RegionDTO;
import org.txf.baxianadminservice.map.domain.entity.Region;
import org.txf.baxianadminservice.map.mapper.RegionMapper;
import org.txf.baxianadminservice.map.service.IMapService;
import org.txf.baxiancommoncache.util.CacheUtil;
import org.txf.baxiancommonredis.service.RedisService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;

/**
 * 地图服务实现类
 */
@Service
public class MapServiceImpl implements IMapService {
    @Autowired
    private RegionMapper regionMapper;

    @Autowired
    private RedisService redisService;

    @Autowired
    private Cache<String, Object> caffeineCache;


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
