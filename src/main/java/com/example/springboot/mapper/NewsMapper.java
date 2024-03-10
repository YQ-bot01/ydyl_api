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
    @Select("SELECT * From news")
    List<News> getAllNews();
}
