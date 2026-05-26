package org.wms.modules.purchase.service;

import org.wms.common.utils.PageDTO;
import org.wms.modules.purchase.domain.po.Supplier;
import com.baomidou.mybatisplus.extension.service.IService;
import org.wms.modules.purchase.domain.query.SuppilerQuery;

/**
 * <p>
 * 供应商表 服务类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
public interface ISupplierService extends IService<Supplier> {

    PageDTO<Supplier> pageQuerySuppiler(SuppilerQuery suppilerQuery);
}
