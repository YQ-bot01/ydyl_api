package com.example.springboot.entity;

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
@TableName("chinese_data")
@ApiModel(value = "ChineseData对象", description = "")
public class ChineseData implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("年份")
    @TableId("Chinese_Year")
    private String chineseYear;

    @ApiModelProperty("基尼系数")
    @TableField("Gini_Coefficient")
    private String giniCoefficient;

    @ApiModelProperty("国内生产总值")
    @TableField("Chinese_GDP")
    private String chineseGdp;

    @ApiModelProperty("国民总收入")
    @TableField("Gross_national_income")
    private String grossNationalIncome;

    @ApiModelProperty("财政收入")
    @TableField("Revenue")
    private String revenue;

    @ApiModelProperty("对外承包合同金额")
    @TableField("Amount_of_external_contract")
    private String amountOfExternalContract;
}
