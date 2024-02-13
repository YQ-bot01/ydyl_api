package com.example.springboot.mapper;

import com.example.springboot.entity.Country;
import com.example.springboot.entity.SilkRoadEncyclopedia;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author renxirui
 * @since 2024-02-05
 */
public interface SilkRoadEncyclopediaMapper extends BaseMapper<SilkRoadEncyclopedia> {
    @Select("SELECT * From silk_road_encyclopedia")
    List<SilkRoadEncyclopedia> getAllEncyclopediaInfo();
}
