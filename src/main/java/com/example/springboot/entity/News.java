package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDate;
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
@TableName("news")
@ApiModel(value = "News对象", description = "")
public class News implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("国家名称")
    @TableField("Country_Name")
    private String countryName;

    @ApiModelProperty("新闻标题")
    @TableField("Title")
    private String title;

    @ApiModelProperty("新闻发布时间")
    @TableField("Time")
    private LocalDate time;

    @ApiModelProperty("新闻来源")
    @TableField("Source")
    private String source;

    @ApiModelProperty("新闻内容")
    @TableField("Content")
    private String content;

    @ApiModelProperty("国家名称ID")
    @TableField("Name_ID")
    private Integer nameId;

    @ApiModelProperty("富文本内容")
    @TableField("Content_html")
    private String contentHtml;
}
