package org.wms.modules.inventory.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.wms.common.utils.PageDTO;
import org.wms.modules.inventory.domain.po.Sku;
import org.wms.modules.inventory.domain.query.SkuQuery;
import org.wms.modules.inventory.domain.vo.SkuVO;
import org.wms.modules.inventory.mapper.SkuMapper;
import org.wms.modules.inventory.service.ISkuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * SKU主表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
public class SkuServiceImpl extends ServiceImpl<SkuMapper, Sku> implements ISkuService {

    @Override
    public PageDTO<SkuVO> pageQuerySku(SkuQuery query) {
        // 构建分页对象
        Page<Sku> page = new Page<>(query.getPageNo(), query.getPageSize());

        // 添加排序（按更新时间倒序）
        page.addOrder(OrderItem.desc("updated_time"));

        // 构建查询条件
        LambdaQueryWrapper<Sku> wrapper = new LambdaQueryWrapper<>();

        // 根据SKU编码模糊查询
        if (StrUtil.isNotEmpty(query.getSkuCode())) {
            wrapper.like(Sku::getSkuCode, query.getSkuCode());
        }

        // 根据商品名称模糊查询
        if (StrUtil.isNotEmpty(query.getProductName())) {
            wrapper.like(Sku::getProductName, query.getProductName());
        }

        // 根据分类ID精确查询
        if (query.getCategoryId() != null) {
            wrapper.eq(Sku::getCategoryId, query.getCategoryId());
        }

        // 根据品牌查询
        if (StrUtil.isNotEmpty(query.getBrand())) {
            wrapper.eq(Sku::getBrand, query.getBrand());
        }

        // 根据状态查询
        if (query.getStatus() != null) {
            wrapper.eq(Sku::getStatus, query.getStatus());
        }

        // 价格区间查询
        if (query.getMinPrice() != null) {
            wrapper.ge(Sku::getSalePrice, query.getMinPrice());
        }
        if (query.getMaxPrice() != null) {
            wrapper.le(Sku::getSalePrice, query.getMaxPrice());
        }

        // 时间范围查询
        if (query.getStartTime() != null) {
            wrapper.ge(Sku::getCreatedTime, query.getStartTime());
        }
        if (query.getEndTime() != null) {
            wrapper.le(Sku::getCreatedTime, query.getEndTime());
        }

        // 执行分页查询
        Page<Sku> skuPage = this.page(page, wrapper);
        // 转换为VO
        return PageDTO.of(skuPage, SkuVO.class);
    }
}
