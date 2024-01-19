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
@TableName("school")
@ApiModel(value = "School对象", description = "")
public class School implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("大学名称")
    @TableField("School_name")
    private String schoolName;

    @ApiModelProperty("大学校徽")
    @TableField("School_imgurl")
    private String schoolImgurl;

    @ApiModelProperty("大学介绍")
    @TableField("School_introduce")
    private String schoolIntroduce;

    @ApiModelProperty("经纬度")
    @TableField("School_point")
    private String schoolPoint;
}
