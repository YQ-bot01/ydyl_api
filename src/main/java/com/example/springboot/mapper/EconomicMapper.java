package com.example.springboot.mapper;

import com.example.springboot.entity.Economic;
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
public interface EconomicMapper extends BaseMapper<Economic> {
    @Select("SELECT Country_Name, Use_foreign_money, Invest_foreign_money, Year FROM economic")
    List<Map<String, Object>> getMinvestmentInfo();

    @Select("SELECT Country_Name, Total_import_and_export, Import, Export, Year FROM economic")
    List<Map<String, Object>> getMtradeInfo();

    @Select("SELECT Country_Name, Total_output_value, Year FROM economic")
    List<Map<String, Object>> getMproductInfo();

    @Select("SELECT DISTINCT Year FROM economic")
    List<Map<String, Object>> getMUeconomic();
}
