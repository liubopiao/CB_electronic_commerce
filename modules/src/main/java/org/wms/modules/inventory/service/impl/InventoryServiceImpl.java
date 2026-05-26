package org.wms.modules.inventory.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.springframework.transaction.annotation.Transactional;
import org.wms.common.utils.PageDTO;
import org.wms.modules.inventory.domain.dto.InventoryDTO;
import org.wms.modules.inventory.domain.po.Inventory;
import org.wms.modules.inventory.domain.po.InventoryTransaction;
import org.wms.modules.inventory.domain.query.InventoryQuery;
import org.wms.modules.inventory.domain.vo.InventoryVO;
import org.wms.modules.inventory.mapper.InventoryMapper;
import org.wms.modules.inventory.service.IInventoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.wms.modules.order.domain.po.SalesOrder;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 库存表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
public class InventoryServiceImpl extends ServiceImpl<InventoryMapper, Inventory> implements IInventoryService {

    @Override
    public PageDTO<InventoryVO> pageQueryInventory(InventoryQuery inventoryQuery) {
        Page<Inventory> page = inventoryQuery.toMpPage();

        Integer maxInventory = inventoryQuery.getMaxInventory(); // 最高库存预警
        Integer minInventory = inventoryQuery.getMinInventory(); // 最低库存预警

        // 构建查询条件
        LambdaQueryChainWrapper<Inventory> wrapper = lambdaQuery();

        // 库存不足条件（可用库存 < 最低预警线）
        if (minInventory != null) {
            wrapper.or(w -> w.lt(Inventory::getQuantityAvailable, minInventory));
        }

        // 库存超量条件（可用库存 > 最高预警线）
        if (maxInventory != null) {
            wrapper.or(w -> w.gt(Inventory::getQuantityAvailable, maxInventory));
        }

        // 执行查询
        Page<Inventory> p = wrapper.page(page);
        return PageDTO.of(p, InventoryVO.class);
    }

    @Override
    @Transactional
    public void saveInventory(InventoryDTO inventoryDTO) {

        Inventory inventory = BeanUtil.copyProperties(inventoryDTO, Inventory.class);
        int beforeQuantity = inventory.getQuantityOnHand();
        int afterQuantity = inventoryDTO.getAfterQuantity();

        inventory.setQuantityOnHand(afterQuantity);
        // 记录流水
        InventoryTransaction transaction = new InventoryTransaction();
        transaction.setSkuId(inventory.getSkuId());
        transaction.setSkuCode(inventory.getSkuCode());
        transaction.setTransactionType(inventoryDTO.getTransactionType());
        transaction.setChangeQuantity(afterQuantity-beforeQuantity);
        transaction.setBeforeQuantity(beforeQuantity);
        transaction.setAfterQuantity(afterQuantity);
        transaction.setReferenceType(inventoryDTO.getReferenceType());
        transaction.setCreatedTime(LocalDateTime.now());

        Db.save(transaction);

        Inventory existing = this.lambdaQuery()
                .eq(Inventory::getSkuId, inventory.getSkuId())
                .one();
        // 4. 根据是否存在决定保存或更新
        if (existing == null) {
            // 不存在：新增
            this.save(inventory);
        } else {
            // 存在：用已有 ID 更新
            inventory.setId(existing.getId());
            this.updateById(inventory);
        }
    }

    @Override
    public void removeInventory(InventoryDTO inventoryDTO) {
        //从库存表删除,库存流水表改动
        Inventory inventory = BeanUtil.copyProperties(inventoryDTO, Inventory.class);
        int beforeQuantity = inventory.getQuantityOnHand();
        int afterQuantity = inventoryDTO.getAfterQuantity();

        inventory.setQuantityOnHand(afterQuantity);
        // 记录流水
        InventoryTransaction transaction = new InventoryTransaction();
        transaction.setSkuId(inventory.getSkuId());
        transaction.setSkuCode(inventory.getSkuCode());
        transaction.setTransactionType(inventoryDTO.getTransactionType());
        transaction.setChangeQuantity(afterQuantity-beforeQuantity);
        transaction.setBeforeQuantity(beforeQuantity);
        transaction.setAfterQuantity(afterQuantity);
        transaction.setReferenceType(inventoryDTO.getReferenceType());
        transaction.setCreatedTime(LocalDateTime.now());

        Db.save(transaction);

        Inventory existing = this.lambdaQuery()
                .eq(Inventory::getSkuId, inventory.getSkuId())
                .one();
        // 4. 根据是否存在决定更新
        if (existing != null) {
            inventory.setId(existing.getId());
            this.updateById(inventory);
        }
    }

    @Override
    @Transactional
    public void updateInventoryById(InventoryDTO inventoryDTO) {
        int beforeQuantity = inventoryDTO.getQuantityOnHand();
        Long skuId = inventoryDTO.getSkuId();
        String skuCode = inventoryDTO.getSkuCode();
        Inventory inventory=new Inventory();
        Inventory existing = Db.lambdaQuery(Inventory.class)
                .eq(Inventory::getSkuId, skuId)
                .one();
        //检查是否存在
        if (existing == null) {
            throw new RuntimeException("库存记录不存在，skuId：" + skuId);
        }

        inventory.setId(existing.getId());
        BeanUtil.copyProperties(inventoryDTO, inventory, CopyOptions.create()
                .setIgnoreNullValue(true));
        Integer afterQuantity = inventoryDTO.getAfterQuantity();
        if (afterQuantity != null) {
            inventory.setQuantityOnHand(afterQuantity);
        }

        this.updateById(inventory);

        if(afterQuantity!=null){
            InventoryTransaction transaction=new InventoryTransaction();
            // 关键字段
            transaction.setSkuId(skuId);
            transaction.setSkuCode(skuCode);
            transaction.setTransactionType("ADJUST");
            transaction.setChangeQuantity(afterQuantity - beforeQuantity);
            transaction.setBeforeQuantity(beforeQuantity);
            transaction.setAfterQuantity(afterQuantity);
            Db.save(transaction);
        }
    }
}
