package com.example.springboot.service.impl;

import com.example.springboot.entity.ChineseData;
import com.example.springboot.mapper.ChineseDataMapper;
import com.example.springboot.service.IChineseDataService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author swb
 * @since 2023-10-06
 */
@Service
public class ChineseDataServiceImpl extends ServiceImpl<ChineseDataMapper, ChineseData> implements IChineseDataService {

    @Autowired
    ChineseDataMapper chineseDataMapper;

    public Map<String, Object> getChineseInfo() {
        List<Map<String, Object>> data = chineseDataMapper.getChineseInfo();
        List<Map<String, Object>> yearData = chineseDataMapper.getYears();
        int firstYear = 2012;
        List<Integer> yearList = new ArrayList<>();

        for (int i = 0; i < data.size(); i++) {
            yearList.add(Integer.parseInt(yearData.get(i).get("Chinese_Year").toString()));
        }

        Map<String, Object> chineseData = new HashMap<>();
        chineseData.put("year", yearList);

        for (int i = 0; i < data.size(); i++) {
            firstYear++;
            List<Map<String, Object>> arrList = new ArrayList<>();
            for (Map.Entry<String, Object> entry : data.get(i).entrySet()) {
                Map<String, Object> arrItem = new HashMap<>();
                String key = entry.getKey();
                Object value = entry.getValue();
                arrItem.put("name", translateToName(key));
                arrItem.put("data", value);
                arrList.add(arrItem);
            }
            chineseData.put(String.valueOf(firstYear), arrList);
        }

        return chineseData;
    }

    private String translateToName(String key) {
        switch (key) {
            case "Gini_Coefficient":
                return "基尼系数";
            case "Chinese_GDP":
                return "国内生产总值";
            case "Gross_national_income":
                return "国民总收入";
            case "Revenue":
                return "财政收入";
            case "Amount_of_external_contract":
                return "对外承包合同金额";
            default:
                return key;
        }
    }
}
