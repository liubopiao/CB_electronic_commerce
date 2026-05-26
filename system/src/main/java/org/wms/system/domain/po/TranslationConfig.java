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
 * 翻译配置表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("translation_config")
@ApiModel(value="TranslationConfig对象", description="翻译配置表")
public class TranslationConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "翻译引擎：BAIDU/BING/YOUDAO/ALIYUN")
    private String engineName;

    @ApiModelProperty(value = "API Key")
    private String apiKey;

    @ApiModelProperty(value = "API Secret")
    private String apiSecret;

    @ApiModelProperty(value = "App ID")
    private String appId;

    @ApiModelProperty(value = "是否默认引擎")
    private Integer isDefault;

    @ApiModelProperty(value = "是否启用")
    private Integer isActive;

    private LocalDateTime createdTime;

    private LocalDateTime updatedTime;


}
