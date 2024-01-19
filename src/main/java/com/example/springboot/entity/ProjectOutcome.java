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
@TableName("project_outcome")
@ApiModel(value = "ProjectOutcome对象", description = "")
public class ProjectOutcome implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("项目ID")
    @TableId("Project_ID")
    private Integer projectId;

    @ApiModelProperty("项目名称")
    @TableField("Projecj_name")
    private String projecjName;

    @ApiModelProperty("项目描述")
    @TableField("Project_content")
    private String projectContent;

    @ApiModelProperty("图片路径")
    @TableField("Project_imgurl")
    private String projectImgurl;

    @ApiModelProperty("视频路径")
    @TableField("Project_videourl")
    private String projectVideourl;
}
