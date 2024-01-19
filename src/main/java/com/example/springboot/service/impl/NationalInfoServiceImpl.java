package com.example.springboot.service.impl;

import com.example.springboot.entity.NationalInfo;
import com.example.springboot.mapper.NationalInfoMapper;
import com.example.springboot.service.INationalInfoService;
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
public class NationalInfoServiceImpl extends ServiceImpl<NationalInfoMapper, NationalInfo> implements INationalInfoService {
    @Autowired
    NationalInfoMapper nationalInfoMapper;

    public List<Map<String, Object>> getSflagInfo() {
        List<NationalInfo> nationalInfos = nationalInfoMapper.Mflag_Info();

        String ip = "http://localhost:9090/static";
        List<Map<String, Object>> results = new ArrayList<>();
        for (NationalInfo nationalInfo : nationalInfos) {
            Map<String, Object> result = new HashMap<>();
            result.put("Country_ID", nationalInfo.getCountryId());
            result.put("Country_Name", nationalInfo.getCountryName());
            result.put("Country_FlagUrl", ip + nationalInfo.getCountryFlagurl());
            result.put("Country_Class", nationalInfo.getCountryClass());
            results.add(result);
        }

        return results;
    }
}
