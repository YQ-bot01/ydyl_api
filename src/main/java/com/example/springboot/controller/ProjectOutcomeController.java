package com.example.springboot.controller;

import com.example.springboot.commom.Result;
import com.example.springboot.entity.ProjectOutcome;
import com.example.springboot.entity.School;
import com.example.springboot.mapper.ProjectOutcomeMapper;
import com.example.springboot.mapper.SchoolMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author swb
 * @since 2023-10-06
 */
@CrossOrigin
@RestController
//@RequestMapping("/project-outcome")
public class ProjectOutcomeController {


    @Autowired
    ProjectOutcomeMapper projectOutcomeMapper;

    /**
     * 查询所有丝绸之路相关新闻和视频信息
     */
    @GetMapping("/Projectinfo")
    public Result Projectinfo() {
        List<ProjectOutcome> ProjectList = projectOutcomeMapper.Projectinfo();
        return Result.success(ProjectList);
    }
}
