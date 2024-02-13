package com.example.springboot.service.impl;

import com.example.springboot.entity.CountryData;
import com.example.springboot.mapper.CountryDataMapper;
import com.example.springboot.service.ICountryDataService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.gson.Gson;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
 * @since 2024-02-07
 */
@Service
public class CountryDataServiceImpl extends ServiceImpl<CountryDataMapper, CountryData> implements ICountryDataService {
    @Autowired
    private CountryDataMapper countryDataMapper;

    public String countryGdpInfo() {
        logger.info("开始执行 countryGdpInfo() 方法");


        List<Map<String, Object>> data = countryDataMapper.getMCountryInfo();   logger.info("getMCountryInfo() 返回数据：" + data);

        List<Map<String, Object>> udata = countryDataMapper.getMUcountryInfo(); logger.info("getMUcountryInfo() 返回数据：" + udata);
        List<Map<String, Object>> datayearitem = countryDataMapper.getCountryYearInfo(); logger.info("getCountryYearInfo() 返回数据：" + datayearitem);

        Map<String, String> modelColor = new HashMap<>();
        modelColor.put("阿根廷", "#1DE9B6");
        modelColor.put("奥地利", "#F46E36");
        modelColor.put("波兰", "#04B9FF");
        modelColor.put("俄罗斯", "#5DBD32");
        modelColor.put("古巴", "#FB95D5");
        modelColor.put("韩国", "#BDA29A");
        modelColor.put("尼日利亚", "#6E7074");
        modelColor.put("沙特阿拉伯", "#546570");
        modelColor.put("泰国", "#C4CCD3");
        modelColor.put("土耳其", "#67E0E3");
        modelColor.put("意大利", "#37A2DA");
        modelColor.put("印度尼西亚", "#32C5E9");
        modelColor.put("中国", "#FF0000");
        modelColor.put("越南", "#32C5E9");
        modelColor.put("新加坡", "#9FE6B8");
        modelColor.put("阿联酋", "#FFDB5C");
        modelColor.put("菲律宾", "#FF9F7F");
        modelColor.put("南非", "#FB7293");
        modelColor.put("埃及", "#F22393");
        modelColor.put("马来西亚", "#F22393");logger.info("modelColor：" + modelColor);
        int flag = Integer.parseInt(udata.get(0).get("COUNT(*)").toString());logger.info("flag：" + flag);
        List<List<Object>> itemData = new ArrayList<>(); logger.info("开始执行数据处理逻辑");

        logger.info("遍历 data 列表");
        for (int i = 0; i < data.size(); i += (flag-2)) {logger.info("当前索引范围：" + i + " - " + (i + flag));

            List<Object> arrName = new ArrayList<>();
            List<Object> arrGDP = new ArrayList<>();
            List<String> color = new ArrayList<>();

            for (int j = i; j < i + (flag-2); j++) {
                Map<String, Object> inValue = data.get(j);
                arrName.add(inValue.get("Country_Name"));
                arrGDP.add(inValue.get("GDP"));
                color.add(modelColor.get(inValue.get("Country_Name"))); logger.info("arrName：" + arrName);
                logger.info("arrGDP：" + arrGDP);
                logger.info("color：" + color);

            }

            List<Object> arr = new ArrayList<>();
            arr.add(arrGDP);
            arr.add(arrName);
            arr.add(color);logger.info("arr：" + arr);

            itemData.add(arr);
        }

        List<Integer> arrYear = new ArrayList<>();
        for (Map<String, Object> yearItem : datayearitem) {
            arrYear.add(Integer.parseInt(yearItem.get("Year").toString()));logger.info("arrYear：" + arrYear);
        }

        List<Object> res = new ArrayList<>();
        res.addAll(itemData);
        res.add(arrYear);

        return new Gson().toJson(res);
    }

    private static final Logger logger = LoggerFactory.getLogger(CountryDataServiceImpl.class);
}
