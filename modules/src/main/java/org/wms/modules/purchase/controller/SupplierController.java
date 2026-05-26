package org.wms.modules.purchase.controller;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import org.wms.common.utils.PageDTO;
import org.wms.modules.purchase.domain.po.Supplier;
import org.wms.modules.purchase.domain.query.SuppilerQuery;
import org.wms.modules.purchase.service.ISupplierService;
import org.wms.modules.purchase.service.impl.SupplierServiceImpl;

import java.time.LocalDateTime;

/**
 * <p>
 * 供应商表 前端控制器
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@RestController
@RequestMapping("/supplier")
@RequiredArgsConstructor
public class SupplierController {
    public final ISupplierService supplierService;
    @PostMapping("")
    public void addSupplier(@RequestBody Supplier supplier){
        supplierService.save(supplier);
    }
    @DeleteMapping("{id}")
    public void removeSupplierById(@PathVariable Long id){
        supplierService.removeById(id);
    }
    @PutMapping("")
    public void updateSuppiler(@RequestBody Supplier supplier){
        supplier.setUpdatedTime(LocalDateTime.now());
        supplierService.updateById(supplier);
    }
    @GetMapping("{id}")
    public Supplier getSuppiler(@PathVariable Long id){
        Supplier supplier = supplierService.getById(id);
        return supplier;
    }
    @GetMapping("/list")
    public PageDTO<Supplier> pageQuerySuppiler(SuppilerQuery suppilerQuery){
        return supplierService.pageQuerySuppiler(suppilerQuery);
    }
}
