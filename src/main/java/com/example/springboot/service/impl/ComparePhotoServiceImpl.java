package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.ComparePhoto;
import com.example.springboot.mapper.ComparePhotoMapper;
import com.example.springboot.service.IComparePhotoService;
import org.springframework.stereotype.Service;


@Service
public class ComparePhotoServiceImpl extends ServiceImpl<ComparePhotoMapper, ComparePhoto> implements IComparePhotoService {

}
