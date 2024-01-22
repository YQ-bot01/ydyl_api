package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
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
@TableName("cooperation_documents")
@ApiModel(value = "CooperationDocuments对象", description = "")
public class CooperationDocuments implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("合作文件id")
    @TableId(value = "document_id", type = IdType.AUTO)
    private Integer documentId;

    @ApiModelProperty("合作文件名称	")
    @TableField("document_name")
    private String documentName;

    @ApiModelProperty("相关国家	")
    @TableField("country_name")
    private String countryName;

    @ApiModelProperty("签署时间")
    @TableField("signing_time")
    private LocalDateTime signingTime;

    @ApiModelProperty("文件位置")
    @TableField("file_location")
    private String fileLocation;
}
