package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author swb
 * @since 2024-02-07
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("country_data")
@ApiModel(value = "CountryData对象", description = "")
public class CountryData implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("国家名")
    @TableField("Country_Name")
    private String countryName;

    @ApiModelProperty("年份")
    @TableField("Year")
    private Integer year;

    @ApiModelProperty("国内生产总值")
    @TableField("GDP")
    private Double gdp;
}
