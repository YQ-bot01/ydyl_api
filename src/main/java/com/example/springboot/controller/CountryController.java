package com.example.springboot.controller;

import com.example.springboot.commom.Result;
import com.example.springboot.entity.Country;

import com.example.springboot.mapper.CountryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author root
 * @since 2023-11-11
 */
@RestController
@CrossOrigin
public class CountryController {



        @Autowired
        CountryMapper countryMapper;
    /**
     * 查询所有丝绸之路国家所有信息
     */
    @GetMapping("/country")
    public Result Countryinfo() {
        List<Country> CountryList = countryMapper.Country_info();
        return Result.success(CountryList);
    }
}
