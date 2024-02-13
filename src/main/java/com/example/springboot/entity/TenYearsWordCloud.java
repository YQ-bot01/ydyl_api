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
@TableName("ten_years_word_cloud")
@ApiModel(value = "TenYearsWordCloud对象", description = "")
public class TenYearsWordCloud implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("十年的词id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("十年的中外关于一带一路的词")
    @TableField("name")
    private String name;

    @ApiModelProperty("次数")
    @TableField("value")
    private String value;

    @ApiModelProperty("国家名称")
    @TableField("country_name")
    private String countryName;

    @ApiModelProperty("中文备注")
    @TableField("chinese_name")
    private String chineseName;

    @ApiModelProperty("中文备注")
    @TableField("describe")
    private String describe;
}
