package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.springboot.commom.Result;
import com.example.springboot.entity.ProjectsFirst;
import com.example.springboot.mapper.ProjectsFirstMapper;
import com.example.springboot.service.IProjectsFirstService;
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
 * @since 2024-04-07
 */
@Service
public class ProjectsFirstServiceImpl extends ServiceImpl<ProjectsFirstMapper, ProjectsFirst> implements IProjectsFirstService {
    @Autowired
    ProjectsFirstMapper projectsFirstMapper;

    public List<Map<String, Object>> fetchProjectChilden() {
        // 获取数据库数据
        List<Map<String, Object>> projects = projectsFirstMapper.fetchProjectDetails();

        Map<String, Map<String, List<Map<String, Object>>>> dataMap = new HashMap<>();

        for (Map<String, Object> project : projects) {
            String continent = (String) project.get("continent");
            String country = (String) project.get("country_name");
            String projectName = (String) project.get("project_name");

            dataMap.computeIfAbsent(continent, k -> new HashMap<>())
                    .computeIfAbsent(country, k -> new ArrayList<>())
                    .add(new HashMap<String, Object>() {{
                        put("value", projectName);
                        put("label", projectName);
                    }});
        }

        // 转换为前端所需格式
        List<Map<String, Object>> options = new ArrayList<>();
        dataMap.forEach((continent, countries) -> {
            List<Map<String, Object>> continentChildren = new ArrayList<>();
            countries.forEach((country, projectsList) -> {
                Map<String, Object> countryMap = new HashMap<>();
                countryMap.put("value", country);
                countryMap.put("label", country);
                countryMap.put("children", projectsList);
                continentChildren.add(countryMap);
            });

            Map<String, Object> continentMap = new HashMap<>();
            continentMap.put("value", continent);
            continentMap.put("label", continent);
            continentMap.put("children", continentChildren);

            options.add(continentMap);
        });
        System.out.print(options);
        return options;
    }

}

