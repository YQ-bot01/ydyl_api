package com.example.springboot.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springboot.commom.Result;
import com.example.springboot.entity.School;
import com.example.springboot.service.ISchoolService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zhang
 * @since 2024-01-22
 */
@RestController
@RequestMapping("/school")
public class SchoolController {

    @Resource
    private ISchoolService iSchoolService;

    @RequestMapping(value = "getSchoolByPage", method = RequestMethod.GET)
    public Result getSchoolByPage(@RequestParam(name = "current") long current) {
        // 创建分页对象，指定第一页，每页大小为10
        Page<School> page = new Page<>(current, 20);
        // 执行分页查询
        IPage<School> pageResult = iSchoolService.page(page);
        // List<School> list = iSchoolService.list();
        return Result.success(pageResult);
    }

    @RequestMapping(value = "getSchoolAll", method = RequestMethod.GET)
    public Result getSchoolAll() {

        List<School> schoolAll = iSchoolService.list();
        return Result.success(schoolAll);
    }

    @RequestMapping(value = "searchSchool", method = RequestMethod.POST)
    public Result searchSchool(@RequestParam(name = "schoolName") String schoolName) {
        QueryWrapper<School> wrapper = new QueryWrapper<>();
        wrapper.eq("school_name", schoolName);

        List<School> searchResult = iSchoolService.list(wrapper);

        return Result.success(searchResult);
    }

    @RequestMapping(value = "searchAffiliationSchool", method = RequestMethod.POST)
    public Result searchAffiliationSchool(@RequestParam(name = "affiliation") String affiliation) {
        QueryWrapper<School> wrapper = new QueryWrapper<>();
        wrapper.eq("Affiliation", affiliation);
        wrapper.eq("hasSchoolImage",1);
        List<School> searchResult = iSchoolService.list(wrapper);

        return Result.success(searchResult);
    }

//    @RequestMapping(value = "queryAllianceByPage", method = RequestMethod.GET)
//    public Result queryAllianceByPage(@RequestParam(name = "current") long current) {
//        QueryWrapper<School> wrapper = new QueryWrapper<>();
//        wrapper.groupBy("Affiliation");
//        wrapper.select("Affiliation", "MAX(joinTime) AS joinTime");
//        Page<School> page = new Page<>(current, 20);
//        // 执行分页查询
//        IPage<School> pageResult = iSchoolService.page(page, wrapper);
//        System.out.println(Result.success(pageResult));
//        return Result.success(pageResult);
//    }


}
