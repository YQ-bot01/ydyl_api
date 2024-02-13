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
 * @author renxirui
 * @since 2024-02-05
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("silk_road_encyclopedia")
@ApiModel(value = "SilkRoadEncyclopedia对象", description = "")
public class SilkRoadEncyclopedia implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField("silk_road_terminology")
    private String silkRoadTerminology;

    @TableField("content")
    private String content;
}
