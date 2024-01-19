package com.example.springboot.controller;

import com.example.springboot.commom.Result;
import com.example.springboot.mapper.SchoolMapper;
import com.example.springboot.entity.School;

import com.example.springboot.service.ISchoolService;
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
//@RequestMapping("")
public class SchoolController {
    @Autowired
    SchoolMapper schloolmapper;

//    @RequestMapping("/SchoolInfo")
//    public List<School> SchoolInfo(){
//        return schloolmapper.SchoolInfo(null);
//    }
    /**
     * 查询所有丝绸之路大学联盟信息
     */
    @GetMapping("/SchoolInfo")
    public Result SchoolInfo() {
        List<School> schoolList = schloolmapper.SchoolInfo();
        return Result.success(schoolList);
    }
}
