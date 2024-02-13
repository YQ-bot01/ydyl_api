package com.example.springboot.controller;

import com.example.springboot.mapper.CountryDataMapper;
import com.example.springboot.service.impl.CountryDataServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author swb
 * @since 2024-02-07
 */
@CrossOrigin
@RestController

public class CountryDataController {
    @Autowired
    CountryDataMapper countryDataMapper;

    @Autowired
    CountryDataServiceImpl countryDataService;

    @GetMapping("/countryGdpInfo")
    public String countryGdpInfo() {
        return countryDataService.countryGdpInfo();
    }
}
