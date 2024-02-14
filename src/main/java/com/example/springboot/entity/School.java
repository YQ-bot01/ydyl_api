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
 * @author zhang
 * @since 2024-01-22
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("school")
@ApiModel(value = "School对象")
public class School implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("学校id")
    @TableId(value = "school_id", type = IdType.AUTO)
    private Integer schoolId;

    @ApiModelProperty("学校名称")
    @TableField("school_name")
    private String schoolName;

    @ApiModelProperty("学校简介")
    @TableField("school_profile")
    private String schoolProfile;

    @ApiModelProperty("经纬度")
    @TableField("school_location")
    private String schoolLocation;

    @ApiModelProperty("经度")
    @TableField("school_lng")
    private String schoolLng;

    @ApiModelProperty("纬度")
    @TableField("school_alt")
    private String schoolAlt;

    @ApiModelProperty("所属联盟")
    @TableField("Affiliation")
    private String affiliation;

    @ApiModelProperty("加入时间")
    @TableField("joinTime")
    private String joinTime;

    @ApiModelProperty("是否有学校校徽(1是有0是没有)")
    @TableField(value = "hasSchoolImage")
    private Integer hasSchoolImage;
}
