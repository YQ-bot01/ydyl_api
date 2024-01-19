package com.example.springboot.service.impl;

import com.example.springboot.entity.News;
import com.example.springboot.mapper.NewsMapper;
import com.example.springboot.service.INewsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author swb
 * @since 2023-10-06
 */
@Service
public class NewsServiceImpl extends ServiceImpl<NewsMapper, News> implements INewsService {

}
