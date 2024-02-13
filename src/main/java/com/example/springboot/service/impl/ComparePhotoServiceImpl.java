package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.ComparePhoto;
import com.example.springboot.entity.Country;
import com.example.springboot.mapper.ComparePhotoMapper;
import com.example.springboot.mapper.CountryMapper;
import com.example.springboot.service.IComparePhotoService;
import com.example.springboot.service.ICountryService;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author swb
 * @since 2024-01-22
 */
@Service
public class ComparePhotoServiceImpl extends ServiceImpl<ComparePhotoMapper, ComparePhoto> implements IComparePhotoService {

}
