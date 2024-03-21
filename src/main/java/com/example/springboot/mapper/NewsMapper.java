package com.example.springboot.mapper;

import com.example.springboot.entity.Country;
import com.example.springboot.entity.News;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author Swb
 * @since 2024-03-01
 */
public interface NewsMapper extends BaseMapper<News> {
    @Select("SELECT * FROM `news` WHERE SUBSTRING(time, 1, 4) = '2024' ORDER BY STR_TO_DATE(REPLACE(REPLACE(time, '年', '-'), '月', '-'), '%Y-%m-%d')DESC;\n")
    List<News> getAllNews();
}
