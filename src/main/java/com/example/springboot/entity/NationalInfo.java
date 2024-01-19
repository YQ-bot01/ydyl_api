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
 * @since 2023-10-06
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("national_info")
@ApiModel(value = "NationalInfo对象", description = "")
public class NationalInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("国家编号")
    @TableId(value = "Country_ID", type = IdType.AUTO)
    private Integer countryId;

    @ApiModelProperty("国家名称")
    @TableField("Country_Name")
    private String countryName;

    @ApiModelProperty("人口数量")
    @TableField("Country_Population")
    private String countryPopulation;

    @ApiModelProperty("所属洲")
    @TableField("Country_State")
    private String countryState;

    @ApiModelProperty("人口密度")
    @TableField("Country_PopuDensity")
    private String countryPopudensity;

    @ApiModelProperty("主要民族")
    @TableField("Country_Nation")
    private String countryNation;

    @ApiModelProperty("首都")
    @TableField("Country_Capital")
    private String countryCapital;

    @ApiModelProperty("国土面积")
    @TableField("Country_LandArea")
    private String countryLandarea;

    @ApiModelProperty("GDP总计")
    @TableField("Counrty_TotalGDP")
    private String counrtyTotalgdp;

    @ApiModelProperty("货币")
    @TableField("Country_Currency")
    private String countryCurrency;

    @ApiModelProperty("人均GDP")
    @TableField("Country_PerCapitaGDP")
    private String countryPercapitagdp;

    @ApiModelProperty("官方语言")
    @TableField("Country_OfficialLanguage")
    private String countryOfficiallanguage;

    @ApiModelProperty("人类发展指数")
    @TableField("Country_HumanDevelopment_Index")
    private String countryHumandevelopmentIndex;

    @ApiModelProperty("国旗地址")
    @TableField("Country_FlagUrl")
    private String countryFlagurl;

    @ApiModelProperty("国旗分类")
    @TableField("Country_Class")
    private String countryClass;
}
