package com.example.springboot.controller;

import com.example.springboot.service.impl.EconomicServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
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
public class EconomicController {

    @Autowired
    EconomicServiceImpl economicServicer;

    @GetMapping("/economic")
    public Map<String, Object> economic() {


        return null;
    }

}
