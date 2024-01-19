package com.example.springboot.mapper;

import com.example.springboot.entity.ChineseData;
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
 * @since 2023-10-06
 */
public interface ChineseDataMapper extends BaseMapper<ChineseData> {
    @Select("SELECT Gini_Coefficient,Chinese_GDP,Gross_national_income,Revenue,Amount_of_external_contract FROM `chinese_data`")
    List<Map<String, Object>> getChineseInfo();

    @Select("SELECT Chinese_Year FROM `chinese_data`")
    List<Map<String, Object>> getYears();

}
