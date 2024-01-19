package com.example.springboot.controller;

import com.example.springboot.entity.ProvincialData;
import com.example.springboot.mapper.ProvincialDataMapper;
import com.example.springboot.service.impl.ProvincialDataServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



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
//@RequestMapping("/provincial-data")
public class ProvincialDataController {
    @Autowired
    ProvincialDataMapper provincialDataMapper;

    @Autowired
    ProvincialDataServiceImpl provincialDataService;

    @GetMapping("/Provincialinfo")
    public String Provincialinfo() {
       return provincialDataService.provincialInfo();
    }
}
