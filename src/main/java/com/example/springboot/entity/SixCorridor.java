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
 * @since 2024-01-22
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("six_corridor")
@ApiModel(value = "SixCorridor对象", description = "")
public class SixCorridor implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("走廊id")
    @TableId(value = "corridor_id", type = IdType.AUTO)
    private Integer corridorId;

    @ApiModelProperty("走廊名称")
    @TableField("corridor_name")
    private String corridorName;

    @ApiModelProperty("涉及国家")
    @TableField("corridor_country")
    private String corridorCountry;

    @ApiModelProperty("提出时间")
    @TableField("corridor_proposed_time")
    private String corridorProposedTime;

    @ApiModelProperty("走廊路线")
    @TableField("corridor_route")
    private String corridorRoute;

    @ApiModelProperty("走廊作用")
    @TableField("corridor_role")
    private String corridorRole;
}
