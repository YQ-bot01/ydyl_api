package com.example.springboot.controller;

import com.example.springboot.commom.Result;
import com.example.springboot.entity.Country;
import com.example.springboot.entity.News;
import com.example.springboot.mapper.NewsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author Swb
 * @since 2024-03-01
 */
@CrossOrigin
@RestController

public class NewsController {
    @Autowired
    NewsMapper newsMapper;
    //获取所有新闻
    @PostMapping("/news")
    public Result getAllNews() {
        List<News> newsList = newsMapper.getAllNews();
        return Result.success(newsList);
    }
}
