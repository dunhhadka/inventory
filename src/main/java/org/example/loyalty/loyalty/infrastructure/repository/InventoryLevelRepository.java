package org.example.loyalty.loyalty.infrastructure.repository;

import org.example.loyalty.loyalty.domain.inventory.InventoryLevel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryLevelRepository extends JpaRepository<InventoryLevel, Integer> {
}
