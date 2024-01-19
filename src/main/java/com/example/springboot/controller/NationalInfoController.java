package com.example.springboot.controller;

import com.example.springboot.commom.Result;
import com.example.springboot.entity.NationalInfo;

import com.example.springboot.mapper.NationalInfoMapper;
import com.example.springboot.service.impl.NationalInfoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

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
//@RequestMapping("/national-info")
public class NationalInfoController {

    @Autowired
    NationalInfoMapper nationalInfoMapper;

    @Autowired
    NationalInfoServiceImpl nationalInfoService;

    @GetMapping("/nationinfo")
    public Result nationinfo() {
        List<NationalInfo> nationnalList = nationalInfoMapper.Mnational_Info();
        return Result.success(nationnalList);
    }

    @GetMapping("/flaginfo")
    public ResponseEntity<List<Map<String, Object>>> flaginfo() {
        List<Map<String, Object>> results = nationalInfoService.getSflagInfo();
        return ResponseEntity.ok(results);
    }
}
