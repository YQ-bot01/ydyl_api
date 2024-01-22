package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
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
 * @since 2024-01-22
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("annual_chinese_word_cloud")
@ApiModel(value = "AnnualChineseWordCloud对象", description = "")
public class AnnualChineseWordCloud implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("关键词id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("每年词云图词")
    @TableField("annual_chinese_word")
    private String annualChineseWord;

    @ApiModelProperty("每年词云图词")
    @TableField("annual_chinese_word_count")
    private String annualChineseWordCount;

    @ApiModelProperty("年份")
    @TableField("year")
    private LocalDate year;
}
