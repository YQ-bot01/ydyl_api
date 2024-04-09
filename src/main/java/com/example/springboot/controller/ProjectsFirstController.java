package com.example.springboot.controller;

import com.example.springboot.commom.Result;
import com.example.springboot.entity.Country;
import com.example.springboot.entity.ProjectsFirst;
import com.example.springboot.mapper.CountryDataMapper;
import com.example.springboot.mapper.ProjectsFirstMapper;
import com.example.springboot.service.impl.CountryDataServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    @Autowired
    ProjectsFirstMapper projectsFirstMapper;

    //获取所有项目相关信息
    @PostMapping("/project")
    public Result getAllProjectInfo() {
        List<ProjectsFirst> projectList = projectsFirstMapper.getAllProjects();
        System.out.println(projectList);
        return Result.success(projectList);
    }
}
