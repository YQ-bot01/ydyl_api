package com.example.springboot.controller;

import com.example.springboot.entity.EchartFocusAreas;
import com.example.springboot.mapper.EchartFocusAreasMapper;
import com.example.springboot.service.IEchartFocusAreasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author root
 * @since 2024-02-13
 */
@ResponseBody
@CrossOrigin
@RestController
@RequestMapping("/echarts")

public class EchartFocusAreasController {
    @Resource
    private IEchartFocusAreasService iEchartFocusAreasService;

    @Autowired
    private EchartFocusAreasMapper echartFocusAreasMapper;

    public List<EchartFocusAreas> list(){
        return iEchartFocusAreasService.list();
    }
    @GetMapping("/getEchartFocusAreasAll")
    @RequestMapping(value = "getEchartFocusAreasAll", method = RequestMethod.GET)
    public List<EchartFocusAreas> getEchartFocusAreasAll(){

        List<EchartFocusAreas> echartFocusAreasAll = iEchartFocusAreasService.list();
        return iEchartFocusAreasService.list();
    }
}
