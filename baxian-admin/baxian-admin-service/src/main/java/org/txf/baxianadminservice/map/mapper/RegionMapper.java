package org.txf.baxianadminservice.map.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.txf.baxianadminservice.map.domain.entity.Region;

import java.util.List;


@Mapper
public interface RegionMapper extends BaseMapper<Region> {
    /**
     * 获取区域列表
     * @return
     */
    List<Region> selectRegionList();
}
