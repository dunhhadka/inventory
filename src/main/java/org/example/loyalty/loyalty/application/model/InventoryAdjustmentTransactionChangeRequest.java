package org.example.loyalty.loyalty.application.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class InventoryAdjustmentTransactionChangeRequest {
    private BigDecimal value;

    private BigDecimal beforeValue;

    private ValueType valueType;

    private InventoryLevelChangeType changeType;

    public enum ValueType {
        delta,
        fix
    }
}
