package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.ComparePhoto;
import com.example.springboot.entity.Country;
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
public interface ComparePhotoMapper extends BaseMapper<ComparePhoto> {
    @Select("SELECT * From compare_photo")
    List<ComparePhoto> getAllComparePhotoInfo();
}
