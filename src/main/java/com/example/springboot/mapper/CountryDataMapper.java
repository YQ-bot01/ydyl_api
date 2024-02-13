package com.example.springboot.mapper;

import com.example.springboot.entity.CountryData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author swb
 * @since 2024-02-07
 */
public interface CountryDataMapper extends BaseMapper<CountryData> {
    @Select("SELECT * FROM `country_data` ORDER BY `Year`, GDP")
    List<Map<String, Object>> getMCountryInfo();

    @Select("SELECT COUNT(*) FROM (SELECT Country_Name, COUNT(*) FROM country_data GROUP BY Country_Name) AS cou")
    List<Map<String, Object>> getMUcountryInfo();

    @Select("SELECT DISTINCT `Year` FROM `country_data`")
    List<Map<String, Object>> getCountryYearInfo();
}
