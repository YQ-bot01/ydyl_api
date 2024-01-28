package com.example.springboot.entity;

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
@TableName("school_league_member")
@ApiModel(value = "SchoolLeagueMember对象", description = "")
public class SchoolLeagueMember implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("联盟名称")
    @TableField("school_league_name")
    private String schoolLeagueName;

    @ApiModelProperty("学校名称")
    @TableField("school_name")
    private String schoolName;

    @ApiModelProperty("加入时间")
    @TableField("join_time")
    private LocalDate joinTime;
}
