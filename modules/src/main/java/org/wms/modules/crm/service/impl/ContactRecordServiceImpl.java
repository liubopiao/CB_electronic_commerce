package org.wms.modules.crm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.wms.common.utils.PageDTO;
import org.wms.modules.crm.domain.po.ContactRecord;
import org.wms.modules.crm.domain.query.ContactRecordQuery;
import org.wms.modules.crm.mapper.ContactRecordMapper;
import org.wms.modules.crm.service.IContactRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * <p>
 * 客户联系记录表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ContactRecordServiceImpl extends ServiceImpl<ContactRecordMapper, ContactRecord>
        implements IContactRecordService {

    @Override
    public PageDTO<ContactRecord> pageQueryContactRecord(ContactRecordQuery query) {
        Page<ContactRecord> page = query.toMpPage();
        LambdaQueryWrapper<ContactRecord> wrapper = query.toQueryWrapper();
        Page<ContactRecord> result = this.page(page, wrapper);
        return PageDTO.of(result, ContactRecord.class);
    }

    @Override
    public PageDTO<ContactRecord> getByCustomerId(Long customerId, Integer pageNum, Integer pageSize) {
        Page<ContactRecord> page = new Page<>(pageNum, pageSize);
        Page<ContactRecord> result = lambdaQuery()
                .eq(ContactRecord::getCustomerId, customerId)
                .orderByDesc(ContactRecord::getCreatedTime)
                .page(page);
        return PageDTO.of(result, ContactRecord.class);
    }

    @Override
    public PageDTO<ContactRecord> getPendingFollowUp(Integer pageNum, Integer pageSize) {
        Page<ContactRecord> page = new Page<>(pageNum, pageSize);
        Page<ContactRecord> result = lambdaQuery()
                .eq(ContactRecord::getFollowUpRequired, 1)
                .eq(ContactRecord::getFollowUpStatus, "PENDING")
                .le(ContactRecord::getFollowUpTime, LocalDateTime.now())
                .orderByAsc(ContactRecord::getFollowUpTime)
                .page(page);
        return PageDTO.of(result, ContactRecord.class);
    }

    @Override
    public void completeFollowUp(Long id) {
        ContactRecord record = this.getById(id);
        if (record == null) {
            throw new RuntimeException("联系记录不存在");
        }
        record.setFollowUpStatus("DONE");
        this.updateById(record);
        log.info("完成跟进：id={}, customerId={}", id, record.getCustomerId());
    }
}
