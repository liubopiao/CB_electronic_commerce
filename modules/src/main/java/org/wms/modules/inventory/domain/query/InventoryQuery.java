package org.wms.modules.inventory.domain.query;

import lombok.Data;
import org.wms.common.utils.PageQuery;

@Data
public class InventoryQuery extends PageQuery {
    public Integer maxInventory;
    public Integer minInventory;
}
