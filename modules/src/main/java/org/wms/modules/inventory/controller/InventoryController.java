package org.wms.modules.inventory.controller;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.w3c.dom.stylesheets.LinkStyle;
import org.wms.common.utils.PageDTO;
import org.wms.modules.inventory.domain.dto.InventoryDTO;
import org.wms.modules.inventory.domain.po.Inventory;
import org.wms.modules.inventory.domain.query.InventoryQuery;
import org.wms.modules.inventory.domain.vo.InventoryVO;
import org.wms.modules.inventory.service.IInventoryService;

import java.util.List;

/**
 * <p>
 * 库存表 前端控制器
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@RestController
@RequestMapping("/inventory")
@Api("库存")
@RequiredArgsConstructor
public class InventoryController {

    public final IInventoryService iInventoryService;

    @ApiOperation("入库")
    @PostMapping("/add")
    public void addInventory(@RequestBody InventoryDTO inventoryDTO){
        iInventoryService.saveInventory(inventoryDTO);
    }

    @ApiOperation("出库")
    @PostMapping("/remove")
    public void removeInventory(@RequestBody InventoryDTO inventoryDTO){
        iInventoryService.removeInventory(inventoryDTO);
    }

    @ApiOperation("修改库存")
    @PatchMapping("/update")
    public void updateInventory(@RequestBody InventoryDTO inventoryDTO){
        iInventoryService.updateInventoryById(inventoryDTO);
    }

    @ApiOperation("查询库存")
    @GetMapping("{id}")
    public InventoryVO getInventory(@PathVariable("id") Long id){
        Inventory inventory = iInventoryService.getById(id);
        InventoryVO inventoryVO = BeanUtil.copyProperties(inventory, InventoryVO.class);
        return inventoryVO;
    }

    @ApiOperation("列表查询")
    @GetMapping("/list")
    public PageDTO<InventoryVO> PageQueryInventory(InventoryQuery inventoryQuery){
        return iInventoryService.pageQueryInventory(inventoryQuery);
    }

}
