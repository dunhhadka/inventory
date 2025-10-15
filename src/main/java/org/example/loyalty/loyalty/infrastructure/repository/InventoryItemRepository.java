package org.example.loyalty.loyalty.infrastructure.repository;

import org.example.loyalty.loyalty.domain.inventory.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Integer> {

}
