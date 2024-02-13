package com.example.springboot.mapper;

import com.example.springboot.entity.Country;
import com.example.springboot.entity.TenYearsWordCloud;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author swb
 * @since 2024-01-22
 */
public interface TenYearsWordCloudMapper extends BaseMapper<TenYearsWordCloud> {
    @Select("SELECT * From ten_years_word_cloud")
    List<TenYearsWordCloud> getTenYearsWordCloud();
}
