package com.example.springboot.controller;

import com.example.springboot.commom.Result;
import com.example.springboot.entity.ComparePhoto;
import com.example.springboot.entity.Country;
import com.example.springboot.mapper.ComparePhotoMapper;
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
@CrossOrigin
@RestController
public class ComparePhotoController {
    @Autowired
    ComparePhotoMapper comparePhotoMapper;

    @GetMapping("/comparePhoto")
    public Result getAllComparePhoto(){
        List<ComparePhoto> comparePhotoList = comparePhotoMapper.getAllComparePhotoInfo();
        System.out.println(comparePhotoList);
        return Result.success(comparePhotoList);
    }

}
