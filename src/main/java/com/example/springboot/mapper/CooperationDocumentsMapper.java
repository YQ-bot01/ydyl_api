package com.example.springboot.mapper;

import com.example.springboot.entity.CooperationDocuments;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.SilkRoadEncyclopedia;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author swb
 * @since 2024-01-22
 */
public interface CooperationDocumentsMapper extends BaseMapper<CooperationDocuments> {
    @Select("SELECT * From cooperation_documents")
    List<CooperationDocuments> getAllCooperationDocuments();
}
