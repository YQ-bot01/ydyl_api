package com.example.springboot.controller;

import com.example.springboot.commom.Result;
import com.example.springboot.entity.Country;
import com.example.springboot.entity.TenYearsWordCloud;
import com.example.springboot.mapper.CountryMapper;
import com.example.springboot.mapper.TenYearsWordCloudMapper;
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
 * @since 2024-01-22
 */
//@RestController
//@RequestMapping("/ten-years-word-cloud")
//public class TenYearsWordCloudController {
//
//}



/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author swb
 * @since 2024-01-22
 */
@CrossOrigin
@RestController

public class TenYearsWordCloudController {


    @Autowired
    TenYearsWordCloudMapper tenYearsWordCloudMapper;

    //获取所有国家相关信息
    @GetMapping("/tenYearsWordCloud")
    public Result getAllCountryInfo() {
        List<TenYearsWordCloud> tenYearsWordCloudList = tenYearsWordCloudMapper.getTenYearsWordCloud();
        return Result.success(tenYearsWordCloudList);
    }

}

