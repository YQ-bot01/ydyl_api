package com.example.springboot.mapper;

import com.example.springboot.entity.Country;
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
public interface CountryMapper extends BaseMapper<Country> {
    @Select("SELECT * From country")
    List<Country> getAllCountryInfo();
}
