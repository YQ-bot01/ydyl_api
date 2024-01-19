package com.example.springboot.service.impl;


import com.example.springboot.entity.ProvincialData;
import com.example.springboot.mapper.ProvincialDataMapper;
import com.example.springboot.service.IProvincialDataService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;


import com.google.gson.Gson;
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
public class ProvincialDataServiceImpl extends ServiceImpl<ProvincialDataMapper, ProvincialData> implements IProvincialDataService {

    @Autowired
    private ProvincialDataMapper provincialDataMapper;
    public String provincialInfo() {
        List<Map<String, Object>> data = provincialDataMapper.getMprovincialInfo();
        List<Map<String, Object>> udata = provincialDataMapper.getMUprovincialInfo();
        List<Map<String, Object>> datayearitem = provincialDataMapper.getMUprovinvialyearInfo();

        Map<String, String> modelColor = new HashMap<>();
        modelColor.put("西藏", "#1DE9B6");
        modelColor.put("青海", "#F46E36");
        modelColor.put("宁夏", "#04B9FF");
        modelColor.put("海南", "#5DBD32");
        modelColor.put("甘肃", "#FB95D5");
        modelColor.put("新疆", "#BDA29A");
        modelColor.put("云南", "#6E7074");
        modelColor.put("重庆", "#546570");
        modelColor.put("吉林", "#C4CCD3");
        modelColor.put("广西", "#67E0E3");
        modelColor.put("黑龙江", "#37A2DA");
        modelColor.put("陕西", "#32C5E9");
        modelColor.put("内蒙古", "#9FE6B8");
        modelColor.put("上海", "#FFDB5C");
        modelColor.put("福建", "#FF9F7F");
        modelColor.put("辽宁", "#FB7293");
        modelColor.put("浙江", "#FF0000");
        modelColor.put("广东", "#CC0000");

        int flag = Integer.parseInt(udata.get(0).get("COUNT(*)").toString());
        List<List<Object>> itemData = new ArrayList<>();

        for (int i = 0; i < data.size(); i += flag) {
            List<Object> arrName = new ArrayList<>();
            List<Object> arrGDP = new ArrayList<>();
            List<String> color = new ArrayList<>();

            for (int j = i; j < i + flag; j++) {
                Map<String, Object> inValue = data.get(j);
                arrName.add(inValue.get("Provin_name"));
                arrGDP.add(inValue.get("GDP"));
                color.add(modelColor.get(inValue.get("Provin_name")));
            }

            List<Object> arr = new ArrayList<>();
            arr.add(arrGDP);
            arr.add(arrName);
            arr.add(color);
            itemData.add(arr);
        }

        List<Integer> arrYear = new ArrayList<>();
        for (Map<String, Object> yearItem : datayearitem) {
            arrYear.add(Integer.parseInt(yearItem.get("Year").toString()));
        }

        List<Object> res = new ArrayList<>();
        res.addAll(itemData);
        res.add(arrYear);

        return new Gson().toJson(res);
    }
}
