package com.example.springboot.service.impl;

import com.example.springboot.entity.Country;
import com.example.springboot.mapper.CountryMapper;
import com.example.springboot.service.ICountryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author root
 * @since 2023-11-11
 */
@Service
public class CountryServiceImpl extends ServiceImpl<CountryMapper, Country> implements ICountryService {

}
