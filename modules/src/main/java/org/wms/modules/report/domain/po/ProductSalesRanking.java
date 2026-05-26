package org.wms.modules.report.domain.po;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDate;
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
 * 商品销售排行表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("product_sales_ranking")
@ApiModel(value="ProductSalesRanking对象", description="商品销售排行表")
public class ProductSalesRanking implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long skuId;

    private String skuCode;

    private String productName;

    @ApiModelProperty(value = "统计周期：DAY/WEEK/MONTH")
    private String statPeriod;

    private LocalDate statStartDate;

    private LocalDate statEndDate;

    @ApiModelProperty(value = "销售数量")
    private Integer salesQuantity;

    @ApiModelProperty(value = "销售金额")
    private BigDecimal salesAmount;

    @ApiModelProperty(value = "排名")
    private Integer ranking;

    @ApiModelProperty(value = "排名类型：QUANTITY数量/AMOUNT金额")
    private String rankingType;

    private LocalDateTime createdTime;


}
