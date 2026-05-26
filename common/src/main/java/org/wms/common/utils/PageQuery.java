package org.wms.common.utils;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel(description = "分页查询实体")
public class PageQuery {
    private Integer pageNo = 1;
    private Integer pageSize = 5;
    // 排序字段（用于接口接收，但实际使用时需要转换）
    private String sortBy;    // 排序字段名 "balance"
    private Boolean isAsc = true;    // 是否升序

    public <T> Page<T> toMpPage(OrderItem... items) {
        //构建分页条件
        Page<T> page = Page.of(pageNo, pageSize);
        //构建查询条件
        if (StrUtil.isNotBlank(sortBy)) {
            page.addOrder(new OrderItem(sortBy, isAsc));
        } else if (items != null) {
            page.addOrder(items);
        }
        return page;
    }

    public <T> Page<T> toMpPage(String defaultSortby, boolean defaultAsc) {
        return toMpPage(new OrderItem(defaultSortby, defaultAsc));
    }

    public <T> Page<T> toMpPageDefaultSortByCreateTime() {
        return toMpPage(new OrderItem("create_time", false));
    }

    public <T> Page<T> toMpPageDefaultSortByUpdateTime() {
        return toMpPage(new OrderItem("update_time", false));
    }
}