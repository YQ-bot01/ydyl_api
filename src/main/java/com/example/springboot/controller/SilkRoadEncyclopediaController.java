package com.example.springboot.controller;

import com.example.springboot.commom.Result;
import com.example.springboot.entity.Country;
import com.example.springboot.entity.SilkRoadEncyclopedia;
import com.example.springboot.mapper.CountryMapper;
import com.example.springboot.mapper.SilkRoadEncyclopediaMapper;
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
 * @author renxirui
 * @since 2024-02-05
 */
@CrossOrigin
@RestController
public class SilkRoadEncyclopediaController {
    @Autowired
    SilkRoadEncyclopediaMapper silkRoadEncyclopediaMapper;

    //获取所有国家相关信息
    @GetMapping("/encyclopediaList")
    public Result getAllEncyclopediaInfo() {
        List<SilkRoadEncyclopedia> encyclopediaList = silkRoadEncyclopediaMapper.getAllEncyclopediaInfo();
//        System.out.println("丝路百科内容：" + encyclopediaList);
        return Result.success(encyclopediaList);
    }

}
