package org.wms.modules.inventory.controller;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import org.wms.common.utils.PageDTO;
import org.wms.modules.inventory.domain.dto.SkuDTO;
import org.wms.modules.inventory.domain.po.Sku;
import org.wms.modules.inventory.domain.query.SkuQuery;
import org.wms.modules.inventory.domain.vo.SkuVO;
import org.wms.modules.inventory.service.ISkuService;

import java.time.LocalDateTime;

/**
 * <p>
 * SKU主表 前端控制器
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@RestController
@RequestMapping("/sku")
@Api(tags = "SKU管理")
@RequiredArgsConstructor
public class SkuController {

    private final ISkuService skuService;

    @ApiOperation("新增SKU")
    @PostMapping("")
    public void addSku(@RequestBody SkuDTO skuDTO) {
        Sku sku = BeanUtil.copyProperties(skuDTO, Sku.class);
        sku.setCreatedTime(LocalDateTime.now());
        sku.setUpdatedTime(LocalDateTime.now());
        skuService.save(sku);
    }

    @ApiOperation("删除SKU")
    @DeleteMapping("{id}")
    public void removeSku(@PathVariable("id") Long id) {
        skuService.removeById(id);
    }

    @ApiOperation("修改SKU")
    @PatchMapping("{id}")
    public void updateSku(
            @RequestBody SkuDTO skuDTO,
            @PathVariable("id") Long id) {
        Sku sku = new Sku();
        sku.setId(id);
        BeanUtil.copyProperties(skuDTO, sku, CopyOptions.create()
                .setIgnoreNullValue(true));
        sku.setUpdatedTime(LocalDateTime.now());
        skuService.updateById(sku);
    }

    @ApiOperation("查询SKU详情")
    @GetMapping("{id}")
    public SkuVO getSku(@PathVariable("id") Long id) {
        Sku sku = skuService.getById(id);
        SkuVO skuVO = BeanUtil.copyProperties(sku, SkuVO.class);
        return skuVO;
    }

    @ApiOperation("列表查询")
    @GetMapping("/list")
    public PageDTO<SkuVO> pageQuerySku(SkuQuery skuQuery) {
        return skuService.pageQuerySku(skuQuery);
    }
}
