package com.example.springboot.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springboot.commom.Result;
import com.example.springboot.entity.School;
import com.example.springboot.entity.SchoolLeague;
import com.example.springboot.service.ISchoolLeagueService;
import com.example.springboot.service.ISchoolService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author swb
 * @since 2024-01-22
 */
@RestController
@RequestMapping("/school-league")
public class SchoolLeagueController {
    @Resource
    private ISchoolLeagueService iSchoolLeagueService;
    @RequestMapping(value = "queryAllianceByPage", method = RequestMethod.GET)
    public Result queryAllianceByPage(@RequestParam(name = "current") long current) {
        QueryWrapper<SchoolLeague> wrapper = new QueryWrapper<>();
//        wrapper.groupBy("Affiliation");
//        wrapper.select("Affiliation", "MAX(joinTime) AS joinTime");
//        Page<School> page = new Page<>(current, 20);
        // 执行分页查询
//        IPage<School> pageResult = iSchoolService.page(page, wrapper);
        List<SchoolLeague> pageResult = iSchoolLeagueService.list(wrapper);
        System.out.println(Result.success(pageResult));
        return Result.success(pageResult);
    }
}
