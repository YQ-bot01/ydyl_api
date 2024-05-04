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
 * @since 2024-04-07
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("projects_first")
@ApiModel(value = "ProjectsFirst对象", description = "")
public class ProjectsFirst implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("项目id")
    @TableId(value = "project_id", type = IdType.AUTO)
    private Integer projectId;

    @ApiModelProperty("年份")
    @TableField("year")
    private String year;

    @ApiModelProperty("国家")
    @TableField("country_name")
    private String countryName;

    @ApiModelProperty("所属大洲")
    @TableField("continent")
    private String continent;

    @ApiModelProperty("图片地址")
    @TableField("img")
    private String img;

    @ApiModelProperty("详细信息")
    @TableField("`describe`")
    private String describe;

    @ApiModelProperty("项目名称")
    @TableField("project_name")
    private String projectName;

    @ApiModelProperty("项目领导")
    @TableField("project_leader")
    private String projectLeader;

    @ApiModelProperty("项目类型")
    @TableField("protect_category")
    private String protectCategory;
}
