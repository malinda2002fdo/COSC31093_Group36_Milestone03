package com.scms.inventory.repository;

import com.scms.inventory.model.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<InventoryItem, Long> {

    // Find items by supplier
    List<InventoryItem> findBySupplierId(Long supplierId);

    // Find items by category
    List<InventoryItem> findByCategory(String category);

    // Find items by status
    List<InventoryItem> findByStatus(String status);

    // Find low stock items (quantity below reorder level)
    List<InventoryItem> findByQuantityLessThanEqual(int quantity);
}
