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
 * @author Swb
 * @since 2024-03-01
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("news")
@ApiModel(value = "News对象", description = "")
public class News implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("标题")
    @TableField("title")
    private String title;

    @ApiModelProperty("内容")
    @TableField("brief")
    private String brief;

    @ApiModelProperty("来源")
    @TableField("source")
    private String source;

    @ApiModelProperty("时间")
    @TableField("time")
    private String time;

    @ApiModelProperty("图片链接")
    @TableField("imageurl")
    private String imageurl;

    @ApiModelProperty("关键词")
    @TableField("keywords")
    private String keywords;

    @ApiModelProperty("网页链接")
    @TableField("url")
    private String url;

    @ApiModelProperty("详细内容")
    @TableField("details")
    private String details;

    @ApiModelProperty("沟通方式")
    @TableField("communication")
    private String communication;
}
