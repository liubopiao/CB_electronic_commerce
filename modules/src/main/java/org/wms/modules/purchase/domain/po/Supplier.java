package org.wms.modules.purchase.domain.po;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 供应商表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("supplier")
@ApiModel(value="Supplier对象", description="供应商表")
public class Supplier implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "供应商编号")
    private String supplierNo;

    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @ApiModelProperty(value = "联系人")
    private String contactPerson;

    @ApiModelProperty(value = "联系电话")
    private String contactPhone;

    @ApiModelProperty(value = "联系邮箱")
    private String contactEmail;

    @ApiModelProperty(value = "国家")
    private String country;

    @ApiModelProperty(value = "地址")
    private String address;

    @ApiModelProperty(value = "付款条件：TT/LC/COD")
    private String paymentTerms;

//    @ApiModelProperty(value = "交货天数")
//    private Integer leadTime;

    @ApiModelProperty(value = "合作状态：ACTIVE/INACTIVE")
    private String cooperationStatus;

    @ApiModelProperty(value = "供应商评分 1-5")
    private BigDecimal rating;

    @ApiModelProperty(value = "备注")
    private String remark;

    private LocalDateTime createdTime;

    private LocalDateTime updatedTime;


}
