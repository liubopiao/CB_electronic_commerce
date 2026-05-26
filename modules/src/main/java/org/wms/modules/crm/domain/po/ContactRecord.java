package org.wms.modules.crm.domain.po;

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
 * 客户联系记录表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("contact_record")
@ApiModel(value="ContactRecord对象", description="客户联系记录表")
public class ContactRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long customerId;

    @ApiModelProperty(value = "联系类型：EMAIL邮件/PHONE电话/CHAT在线聊天/MEETING会议")
    private String contactType;

    @ApiModelProperty(value = "方向：INBOUND入站/OUTBOUND出站")
    private String direction;

    @ApiModelProperty(value = "主题")
    private String subject;

    @ApiModelProperty(value = "内容")
    private String content;

    @ApiModelProperty(value = "是否需要跟进")
    private Integer followUpRequired;

    @ApiModelProperty(value = "跟进提醒时间")
    private LocalDateTime followUpTime;

    @ApiModelProperty(value = "跟进状态：PENDING待跟进/DONE已完成")
    private String followUpStatus;

    @ApiModelProperty(value = "操作人")
    private String operator;

    private LocalDateTime createdTime;


}
