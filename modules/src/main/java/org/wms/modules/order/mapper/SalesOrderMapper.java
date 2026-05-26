package org.wms.modules.order.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.wms.modules.order.domain.dto.OrderUpdateDTO;
import org.wms.modules.order.domain.po.SalesOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 * 销售订单表 Mapper 接口
 * </p>
 *
 * @author 
 * @since 2026-05-09
 */
public interface SalesOrderMapper extends BaseMapper<SalesOrder> {

}
