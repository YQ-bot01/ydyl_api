package com.example.springboot.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@TableName("compare_photo")
@ApiModel(value = "ComparePhoto对象", description = "")
public class ComparePhoto {
  private static final long serialVersionUID = 1L;

  @ApiModelProperty("编号")
  @TableId(value = "id", type = IdType.AUTO)
  private long id;
  @ApiModelProperty("名称")
  @TableField("name")
  private String name;
  @ApiModelProperty("经度")
  @TableField("lng")
  private String lng;
  @ApiModelProperty("维度")
  @TableField("lat")
  private String lat;
  @ApiModelProperty("国家")
  @TableField("country_name")
  private String countryName;
  @ApiModelProperty("描述")
  @TableField("describe")
  private String describe;

}
