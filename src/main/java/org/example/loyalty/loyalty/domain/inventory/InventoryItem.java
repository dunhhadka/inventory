package org.example.loyalty.loyalty.domain.inventory;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Getter
@Setter
@Table(name = "inventory_items")
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int storeId;

    private int productId;

    private int variantId;

    private String sku;
    private String barcode;

    private boolean tracked;
    private boolean requireShipping;

    private BigDecimal costPrice;

    private Instant createdAt;
    private Instant updatedAt;
}
