package org.wms.modules.inventory.service;

import org.wms.common.utils.PageDTO;
import org.wms.modules.inventory.domain.po.Sku;
import com.baomidou.mybatisplus.extension.service.IService;
import org.wms.modules.inventory.domain.query.SkuQuery;
import org.wms.modules.inventory.domain.vo.SkuVO;

/**
 * <p>
 * SKU主表 服务类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
public interface ISkuService extends IService<Sku> {

    PageDTO<SkuVO> pageQuerySku(SkuQuery skuQuery);
}
