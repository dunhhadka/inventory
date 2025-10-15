package org.example.loyalty.loyalty.application.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class InventoryTransactionLineItemRequest {
    private int inventoryItemId;

    private List<InventoryAdjustmentTransactionChangeRequest> changes;
}
