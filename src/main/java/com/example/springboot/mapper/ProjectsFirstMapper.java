package com.example.springboot.mapper;

import com.example.springboot.entity.News;
import com.example.springboot.entity.ProjectsFirst;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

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
    //根据类别
    @Select("SELECT * FROM projects_first WHERE protect_category = #{category} Order BY `year` DESC")
    List<ProjectsFirst> getProjectsByCategory(String category);

    //根据国家名字
    @Select("SELECT * FROM `projects_first` WHERE country_name = #{countryName} Order BY `year` DESC")
    List<ProjectsFirst> getProjectsByCountryName(String countryName);

    //根据大洲名
    @Select("SELECT * FROM `projects_first` WHERE continent = #{continent} Order BY `year` DESC")
    List<ProjectsFirst> getProjectByContinent(String continent);

    //三级菜单返回值
    @Select("SELECT country_name ,continent ,project_name FROM projects_first")
    List<Map<String, Object>> fetchProjectDetails();

    //模糊搜索
    @Select("SELECT project_id, country_name, continent, img, project_name, project_leader, protect_category " +
            "FROM projects_first " +
            "WHERE continent LIKE CONCAT('%', #{searchText}, '%') OR " +
            "country_name LIKE CONCAT('%', #{searchText}, '%') OR " +
            "project_name LIKE CONCAT('%', #{searchText}, '%')")
    List<ProjectsFirst> searchProjects(String searchText);
}
