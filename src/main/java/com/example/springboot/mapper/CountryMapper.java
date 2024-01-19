package com.example.springboot.mapper;
import com.example.springboot.entity.Country;
import com.example.springboot.entity.NationalInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;


/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author root
 * @since 2023-11-11
 */
public interface CountryMapper extends BaseMapper<Country> {
    @Select("SELECT ni.Country_Name, ni.Country_FlagUrl, c.Longitude_Latitude FROM national_info ni JOIN country c ON ni.Country_Name = c.Country_Name;")
    List<Country> Country_info();
}
