package com.example.springboot.controller;

import com.example.springboot.commom.Result;
import com.example.springboot.entity.CooperationDocuments;
import com.example.springboot.entity.SilkRoadEncyclopedia;
import com.example.springboot.mapper.CooperationDocumentsMapper;
import com.example.springboot.mapper.SilkRoadEncyclopediaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  获取合作文件接口
 * </p>
 *
 * @author rxr
 * @since 2024-02-15
 */
@CrossOrigin
@RestController
public class CooperationDocumentsController {
    @Autowired
    CooperationDocumentsMapper CooperationDocumentsMapper;

    //获取所有国家相关信息
    @GetMapping("/CooperationDocumentsList")
    public Result getAllCooperationDocuments() {
        List<CooperationDocuments> CooperationDocumentsList = CooperationDocumentsMapper.getAllCooperationDocuments();
        return Result.success(CooperationDocumentsList);
    }
}
