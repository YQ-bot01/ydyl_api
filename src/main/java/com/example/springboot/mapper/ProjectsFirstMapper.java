package com.example.springboot.mapper;

import com.example.springboot.entity.News;
import com.example.springboot.entity.ProjectsFirst;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author swb
 * @since 2024-04-07
 */
public interface ProjectsFirstMapper extends BaseMapper<ProjectsFirst> {
    @Select("SELECT * FROM projects_first ")
    List<ProjectsFirst> getAllProjects();
}
