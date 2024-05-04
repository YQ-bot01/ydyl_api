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
@TableName("school_league")
@ApiModel(value = "SchoolLeague对象", description = "")
public class SchoolLeague implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("学校联盟id")
    @TableId(value = "school_league_id", type = IdType.AUTO)
    private Integer schoolLeagueId;

    @ApiModelProperty("学校联盟名称")
    @TableField("Affiliation")
    private String Affiliation;

    @ApiModelProperty("加入时间")
    @TableField("joinTime")
    private String joinTime;
}
