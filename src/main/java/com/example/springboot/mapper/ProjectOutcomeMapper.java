package com.example.springboot.mapper;

import com.example.springboot.entity.ProjectOutcome;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author swb
 * @since 2023-10-06
 */
public interface ProjectOutcomeMapper extends BaseMapper<ProjectOutcome> {
    @Select("SELECT * from project_outcome")
    List<ProjectOutcome> Projectinfo();
}
