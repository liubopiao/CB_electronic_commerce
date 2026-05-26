package org.wms.system.domain.po;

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
 * 电商平台配置表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("platform_config")
@ApiModel(value="PlatformConfig对象", description="电商平台配置表")
public class PlatformConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "平台：TAOBAO/JD/SHOPIFY/AMAZON")
    private String platformName;

    @ApiModelProperty(value = "API Key")
    private String apiKey;

    @ApiModelProperty(value = "API Secret")
    private String apiSecret;

    @ApiModelProperty(value = "访问令牌")
    private String accessToken;

    @ApiModelProperty(value = "刷新令牌")
    private String refreshToken;

    @ApiModelProperty(value = "令牌过期时间")
    private LocalDateTime tokenExpiryTime;

    @ApiModelProperty(value = "店铺URL")
    private String shopUrl;

    @ApiModelProperty(value = "App ID")
    private String appId;

    @ApiModelProperty(value = "是否启用")
    private Integer isActive;

    @ApiModelProperty(value = "是否启用自动同步")
    private Integer syncEnabled;

    @ApiModelProperty(value = "同步间隔（分钟）")
    private Integer syncIntervalMinutes;

    @ApiModelProperty(value = "最后同步时间")
    private LocalDateTime lastSyncTime;

    private LocalDateTime createdTime;

    private LocalDateTime updatedTime;


}
