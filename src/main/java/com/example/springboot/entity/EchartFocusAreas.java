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

import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author root
 * @since 2024-02-13
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("echart_focus_areas")
@ApiModel(value = "EchartFocusAreas对象", description = "")
public class EchartFocusAreas implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("编号")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("领域与百分比")
    @TableField("areas_percent")
    private String areasPercent;

    @ApiModelProperty("百分比")
    @TableField("percent")
    private Float percent;
}
