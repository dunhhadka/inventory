package org.example.loyalty.loyalty.application.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class InventoryRequest {
    private String idempotencyKey;

    private InventoryAdjustmentBehavior behavior;

    private List<AdjustmentRequest> adjustments;
}
