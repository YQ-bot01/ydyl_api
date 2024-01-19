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
 * @since 2023-10-06
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("economic")
@ApiModel(value = "Economic对象", description = "")
public class Economic implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("国家名称")
    @TableField("Country_Name")
    private String countryName;

    @ApiModelProperty("国家名称ID")
    @TableField("Country_ID")
    private Integer countryId;

    @ApiModelProperty("年份")
    @TableField("Year")
    private String year;

    @ApiModelProperty("国外国家生产总值")
    @TableField("Total_output_value")
    private Double totalOutputValue;

    @ApiModelProperty("中国利用外资")
    @TableField("Use_foreign_money")
    private Double useForeignMoney;

    @ApiModelProperty("中国对外投资")
    @TableField("Invest_foreign_money")
    private Double investForeignMoney;

    @ApiModelProperty("进出口总额")
    @TableField("Total_import_and_export")
    private Double totalImportAndExport;

    @ApiModelProperty("进口总额")
    @TableField("Entrance")
    private Double entrance;

    @ApiModelProperty("出口总额")
    @TableField("Export")
    private Double export;
}
