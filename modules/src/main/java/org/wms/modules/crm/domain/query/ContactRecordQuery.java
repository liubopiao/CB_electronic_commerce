package org.wms.modules.crm.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.wms.common.utils.PageQuery;
import org.wms.modules.crm.domain.po.ContactRecord;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "联系记录查询对象")
public class ContactRecordQuery extends PageQuery {

    @ApiModelProperty(value = "客户ID")
    private Long customerId;

    @ApiModelProperty(value = "联系类型：EMAIL/PHONE/CHAT/MEETING")
    private String contactType;

    @ApiModelProperty(value = "方向：INBOUND/OUTBOUND")
    private String direction;

    @ApiModelProperty(value = "主题（模糊查询）")
    private String subject;

    @ApiModelProperty(value = "是否需要跟进：0-否 1-是")
    private Integer followUpRequired;

    @ApiModelProperty(value = "跟进状态：PENDING/DONE")
    private String followUpStatus;

    @ApiModelProperty(value = "操作人")
    private String operator;

    @ApiModelProperty(value = "创建开始时间")
    private LocalDateTime startCreatedTime;

    @ApiModelProperty(value = "创建结束时间")
    private LocalDateTime endCreatedTime;

    @ApiModelProperty(value = "关键词搜索")
    private String keyword;

    @ApiModelProperty(value = "跟进提醒开始时间")
    private LocalDateTime startFollowUpTime;

    @ApiModelProperty(value = "跟进提醒结束时间")
    private LocalDateTime endFollowUpTime;

    public LambdaQueryWrapper<ContactRecord> toQueryWrapper() {
        LambdaQueryWrapper<ContactRecord> wrapper = new LambdaQueryWrapper<>();

        wrapper.eq(customerId != null, ContactRecord::getCustomerId, customerId)
                .eq(StrUtil.isNotBlank(contactType), ContactRecord::getContactType, contactType)
                .eq(StrUtil.isNotBlank(direction), ContactRecord::getDirection, direction)
                .like(StrUtil.isNotBlank(subject), ContactRecord::getSubject, subject)
                .eq(followUpRequired != null, ContactRecord::getFollowUpRequired, followUpRequired)
                .eq(StrUtil.isNotBlank(followUpStatus), ContactRecord::getFollowUpStatus, followUpStatus)
                .eq(StrUtil.isNotBlank(operator), ContactRecord::getOperator, operator)
                .ge(startCreatedTime != null, ContactRecord::getCreatedTime, startCreatedTime)
                .le(endCreatedTime != null, ContactRecord::getCreatedTime, endCreatedTime)
                .ge(startFollowUpTime != null, ContactRecord::getFollowUpTime, startFollowUpTime)
                .le(endFollowUpTime != null, ContactRecord::getFollowUpTime, endFollowUpTime)
                .and(StrUtil.isNotBlank(keyword), wrapper1 -> wrapper1
                        .like(ContactRecord::getSubject, keyword)
                        .or()
                        .like(ContactRecord::getContent, keyword)
                        .or()
                        .like(ContactRecord::getOperator, keyword)
                )
                .orderByDesc(ContactRecord::getCreatedTime);

        return wrapper;
    }
}
