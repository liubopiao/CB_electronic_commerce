package org.wms.modules.crm.service;

import org.wms.common.utils.PageDTO;
import org.wms.modules.crm.domain.po.ContactRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import org.wms.modules.crm.domain.query.ContactRecordQuery;

/**
 * <p>
 * 客户联系记录表 服务类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
public interface IContactRecordService extends IService<ContactRecord> {

    PageDTO<ContactRecord> pageQueryContactRecord(ContactRecordQuery query);

    PageDTO<ContactRecord> getByCustomerId(Long customerId, Integer pageNum, Integer pageSize);

    PageDTO<ContactRecord> getPendingFollowUp(Integer pageNum, Integer pageSize);

    void completeFollowUp(Long id);
}
