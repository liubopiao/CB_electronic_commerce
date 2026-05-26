package org.wms.modules.purchase.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.wms.common.utils.PageDTO;
import org.wms.modules.order.domain.po.SalesOrder;
import org.wms.modules.order.domain.vo.SalesOrderVO;
import org.wms.modules.purchase.domain.po.Supplier;
import org.wms.modules.purchase.domain.query.SuppilerQuery;
import org.wms.modules.purchase.mapper.SupplierMapper;
import org.wms.modules.purchase.service.ISupplierService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 供应商表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
public class SupplierServiceImpl extends ServiceImpl<SupplierMapper, Supplier> implements ISupplierService {

    @Override
    public PageDTO<Supplier> pageQuerySuppiler(SuppilerQuery suppilerQuery) {
        Page<Supplier> page = suppilerQuery.toMpPage();

        // 3. 分页查询
        Page<Supplier> p = lambdaQuery()
                // 精确匹配
                .eq(suppilerQuery.getSupplierNo() != null,
                        Supplier::getSupplierNo, suppilerQuery.getSupplierNo())
                .eq(suppilerQuery.getCooperationStatus() != null,
                        Supplier::getCooperationStatus, suppilerQuery.getCooperationStatus())
                .eq(suppilerQuery.getPaymentTerms() != null,
                        Supplier::getPaymentTerms, suppilerQuery.getPaymentTerms())
                .eq(suppilerQuery.getCountry() != null,
                        Supplier::getCountry, suppilerQuery.getCountry())

                // 模糊匹配
                .like(suppilerQuery.getSupplierName() != null,
                        Supplier::getSupplierName, suppilerQuery.getSupplierName())
                .like(suppilerQuery.getContactPerson() != null,
                        Supplier::getContactPerson, suppilerQuery.getContactPerson())
                .like(suppilerQuery.getContactPhone() != null,
                        Supplier::getContactPhone, suppilerQuery.getContactPhone())

                // 范围查询（评分）
                .ge(suppilerQuery.getMinRating() != null,
                        Supplier::getRating, suppilerQuery.getMinRating())
                .le(suppilerQuery.getMaxRating() != null,
                        Supplier::getRating, suppilerQuery.getMaxRating())

                // 时间范围
                .ge(suppilerQuery.getStartTime() != null,
                        Supplier::getCreatedTime, suppilerQuery.getStartTime())
                .le(suppilerQuery.getEndTime() != null,
                        Supplier::getCreatedTime, suppilerQuery.getEndTime())
                // 排序
                .orderByDesc(Supplier::getCreatedTime)

                // 执行分页
                .page(page);

        // 4. 转换并返回
        return PageDTO.of(p, Supplier.class);
    }
}
