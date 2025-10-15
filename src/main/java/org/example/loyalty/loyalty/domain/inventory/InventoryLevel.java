package org.example.loyalty.loyalty.domain.inventory;

import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Entity
@Table(name = "inventory_levels")
public class InventoryLevel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int storeId;
    private int productId;
    private int variantId;
    private int inventoryItemId;

    private BigDecimal onHand = BigDecimal.ZERO;
    private BigDecimal available = BigDecimal.ZERO;
    private BigDecimal committed = BigDecimal.ZERO;
    private BigDecimal incoming = BigDecimal.ZERO;

    private Instant createdAt;
    private Instant updatedAt;
}
