package com.example.springboot.mapper;

import com.example.springboot.entity.NationalInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.School;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author swb
 * @since 2023-10-06
 */
public interface NationalInfoMapper extends BaseMapper<NationalInfo> {

    @Select("SELECT * FROM national_info")
    List<NationalInfo> Mnational_Info();


    @Select("SELECT Country_ID, Country_Name, Country_FlagUrl, Country_Class FROM national_info")
    List<NationalInfo> Mflag_Info();
}
