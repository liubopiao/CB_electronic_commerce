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
 * 翻译任务表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("translation_task")
@ApiModel(value="TranslationTask对象", description="翻译任务表")
public class TranslationTask implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "任务ID")
    private String taskId;

    @ApiModelProperty(value = "源文本")
    private String sourceText;

    @ApiModelProperty(value = "源语言")
    private String sourceLang;

    @ApiModelProperty(value = "目标语言")
    private String targetLang;

    @ApiModelProperty(value = "翻译结果")
    private String translatedText;

    @ApiModelProperty(value = "使用的翻译引擎")
    private String engineUsed;

    @ApiModelProperty(value = "状态：PENDING待翻译/SUCCESS成功/FAILED失败")
    private String status;

    @ApiModelProperty(value = "错误信息")
    private String errorMsg;

    private LocalDateTime createdTime;

    @ApiModelProperty(value = "完成时间")
    private LocalDateTime completedTime;


}
