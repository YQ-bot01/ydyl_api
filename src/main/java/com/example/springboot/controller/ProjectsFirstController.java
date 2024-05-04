package com.example.springboot.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.springboot.commom.Result;
import com.example.springboot.entity.Country;
import com.example.springboot.entity.ProjectsFirst;
import com.example.springboot.mapper.CountryDataMapper;
import com.example.springboot.mapper.ProjectsFirstMapper;
import com.example.springboot.service.impl.CountryDataServiceImpl;
import com.example.springboot.service.impl.ProjectsFirstServiceImpl;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author swb
 * @since 2024-04-07
 */
@CrossOrigin
@RestController
//@RequestMapping("/projects-first")
public class ProjectsFirstController {
    @Resource
    ProjectsFirstMapper projectsFirstMapper;

    @Resource
    ProjectsFirstServiceImpl projectsFirstService;

    //获取所有项目相关信息
    @PostMapping("/project")
    public Result getAllProjectInfo() {
        List<ProjectsFirst> projectList = projectsFirstMapper.getAllProjects();
        return Result.success(projectList);
    }

    //根据类别获取数据
    @PostMapping("/projectByCategory")
    public Result getProjectByCategory(String category){
        List<ProjectsFirst> projectCategoryList = projectsFirstMapper.getProjectsByCategory(category);
        return Result.success(projectCategoryList);
    }

    //根据国家名获取数据
    @PostMapping("/projectByCountryName")
    public Result getProjectByCountryName(@RequestBody String[] countryNames){

        //动态传国家名进行查询
        QueryWrapper<ProjectsFirst> queryWrapper = new QueryWrapper<>();
        for (String countryName : countryNames) {
            queryWrapper.or().eq("country_name",countryName);
        }
        List<ProjectsFirst> projectsFirstList = projectsFirstService.list(queryWrapper);

        return Result.success(projectsFirstList);
    }

    //根据大洲名获取数据
    @PostMapping("/projectByContinent")
    public Result getProjectByContinent(@RequestBody String[] continents){
        //动态传大洲名进行查询
        QueryWrapper<ProjectsFirst> queryWrapper = new QueryWrapper<>();
        for (String continent : continents) {
            queryWrapper.or().eq("continent",continent);
        }
        List<ProjectsFirst> projectContinentList = projectsFirstService.list(queryWrapper);

        return Result.success(projectContinentList);
    }

    //根据项目名获取数据
    @PostMapping("/projectByProjectName")
    public Result getProjectByProjectName(@RequestBody String[] projectNames){
        //动态传大洲名进行查询
        QueryWrapper<ProjectsFirst> queryWrapper = new QueryWrapper<>();
        for (String projectName : projectNames) {
            queryWrapper.or().eq("project_name",projectName);
        }
        List<ProjectsFirst> projectProjectNameList = projectsFirstService.list(queryWrapper);

        return Result.success(projectProjectNameList);
    }

    //三级分类
    @PostMapping("/fetchProjectChilden")
    public Result fetchProjectChilden(){
        List<Map<String, Object>> projectChildenList = projectsFirstService.fetchProjectChilden();
        return Result.success(projectChildenList);
    }

    //模糊搜索
    @PostMapping("/projectsFuzzySearch")
    public Result projectsFuzzySearch(@RequestParam String searchText){
        List<ProjectsFirst> projectFuzzyList = projectsFirstMapper.searchProjects(searchText);
        return Result.success(projectFuzzyList);
    }
}
