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
 * @author root
 * @since 2023-11-11
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("country")
@ApiModel(value = "Country对象", description = "")
public class Country implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("国家名字")
    @TableField("Country_Name")
    private String countryName;

    @ApiModelProperty("经纬度")
    @TableField("Longitude_Latitude")
    private String longitudeLatitude;

    @ApiModelProperty("国家图片")
    @TableField("Country_FlagUrl")
    private String countryFlagurl;
}
