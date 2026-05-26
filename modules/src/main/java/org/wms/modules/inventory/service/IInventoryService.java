package org.wms.modules.inventory.service;

import org.wms.common.utils.PageDTO;
import org.wms.modules.inventory.domain.dto.InventoryDTO;
import org.wms.modules.inventory.domain.po.Inventory;
import com.baomidou.mybatisplus.extension.service.IService;
import org.wms.modules.inventory.domain.query.InventoryQuery;
import org.wms.modules.inventory.domain.vo.InventoryVO;

import java.util.List;

/**
 * <p>
 * 库存表 服务类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
public interface IInventoryService extends IService<Inventory> {

    PageDTO<InventoryVO> pageQueryInventory(InventoryQuery inventoryQuery);

    void saveInventory(InventoryDTO inventoryDTO);

    void removeInventory(InventoryDTO inventoryDTO);

    void updateInventoryById(InventoryDTO inventoryDTO);
}
