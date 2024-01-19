package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.web.bind.annotation.GetMapping;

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
@TableName("provincial_data")
@ApiModel(value = "ProvincialData对象", description = "")
public class ProvincialData implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("省名")
    @TableField("Provin_name")
    private String provinName;

    @ApiModelProperty("年份")
    @TableField("Year")
    private Integer year;

    @ApiModelProperty("省内人均消费支出")
    @TableField("GDP")
    private Double gdp;

    @TableId(value = "Provin_id", type = IdType.AUTO)
    private Integer provinId;

    @TableField("cn")
    private String cn;

}

