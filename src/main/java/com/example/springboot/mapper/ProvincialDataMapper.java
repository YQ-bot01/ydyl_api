package com.example.springboot.mapper;

import com.example.springboot.entity.ProvincialData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author swb
 * @since 2023-10-06
 */
public interface ProvincialDataMapper extends BaseMapper<ProvincialData> {


        @Select("SELECT * FROM `provincial_data` ORDER BY `Year`, GDP")
        List<Map<String, Object>> getMprovincialInfo();

        @Select("SELECT COUNT(*) FROM (SELECT Provin_name, COUNT(*) FROM provincial_data GROUP BY Provin_name) AS cou")
        List<Map<String, Object>> getMUprovincialInfo();

        @Select("SELECT DISTINCT `Year` FROM `provincial_data`")
        List<Map<String, Object>> getMUprovinvialyearInfo();

}
