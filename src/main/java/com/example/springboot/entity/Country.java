package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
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
 * @since 2024-01-22
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("country")
@ApiModel(value = "Country对象", description = "")
public class Country implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("国家编号")
    @TableId(value = "country_id", type = IdType.AUTO)
    private Integer countryId;

    @ApiModelProperty("加入时间")
    @TableField("join_year")
    private String joinYear;

    @ApiModelProperty("合作度")
    @TableField("cooperate_index")
    private String cooperateIndex;

    @ApiModelProperty("国家名称")
    @TableField("country_name")
    private String countryName;

    @ApiModelProperty("国家首都")
    @TableField("country_capital")
    private String countryCapital;

    @ApiModelProperty("国家GDP	")
    @TableField("country_gdp")
    private String countryGdp;

    @ApiModelProperty("国家语言")
    @TableField("country_language")
    private String countryLanguage;

    @ApiModelProperty("国家货币")
    @TableField("country_currency")
    private String countryCurrency;

    @ApiModelProperty("双边关系")
    @TableField("bilateral_relations")
    private String bilateralRelations;

    @ApiModelProperty("支柱产业")
    @TableField("pillar_industry")
    private String pillarIndustry;

    @ApiModelProperty("经纬度")
    @TableField("longitude_latitude")
    private String longitudeLatitude;

    @ApiModelProperty("图片位置")
    @TableField("img")
    private String img;

    @ApiModelProperty("经度")
    @TableField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @TableField("latitude")
    private String latitude;

    @ApiModelProperty("加入时间")
    @TableField("join_year")
    private Integer joinYear;
}
