package com.example.springboot.controller;

import com.example.springboot.service.impl.ChineseDataServiceImpl;
import com.example.springboot.service.impl.ProvincialDataServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
//@RequestMapping("/chinese-data")
public class ChineseDataController {
    @Autowired
    ChineseDataServiceImpl chineseDataService;

    @GetMapping("/ChineseInfo")
    public Map<String, Object> ChineseInfo() {
        return chineseDataService.getChineseInfo();
    }

}
