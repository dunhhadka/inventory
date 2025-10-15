package org.example.loyalty.loyalty.application.model;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
public class AdjustmentRequest {
    private int locationId;

    private InventoryAdjustmentReason reason;

    private List<InventoryTransactionLineItemRequest> lineItems;

    private String referenceDocumentName;

    private String referenceDocumentUrl;

    private Instant issuedAt;
}
