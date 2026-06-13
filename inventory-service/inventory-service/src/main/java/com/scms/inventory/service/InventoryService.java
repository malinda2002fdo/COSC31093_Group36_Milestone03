package com.scms.inventory.service;

import com.scms.inventory.model.InventoryItem;
import com.scms.inventory.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    // Get all inventory items
    public List<InventoryItem> getAllItems() {
        return inventoryRepository.findAll();
    }

    // Get item by ID
    public Optional<InventoryItem> getItemById(Long id) {
        return inventoryRepository.findById(id);
    }

    // Add new inventory item
    public InventoryItem createItem(InventoryItem item) {
        return inventoryRepository.save(item);
    }

    // Update inventory item
    public InventoryItem updateItem(Long id, InventoryItem updatedItem) {
        updatedItem.setId(id);
        return inventoryRepository.save(updatedItem);
    }

    // Delete inventory item
    public void deleteItem(Long id) {
        inventoryRepository.deleteById(id);
    }

    // Get items by supplier
    public List<InventoryItem> getItemsBySupplierId(Long supplierId) {
        return inventoryRepository.findBySupplierId(supplierId);
    }

    // Get items by category
    public List<InventoryItem> getItemsByCategory(String category) {
        return inventoryRepository.findByCategory(category);
    }

    // Get items by status
    public List<InventoryItem> getItemsByStatus(String status) {
        return inventoryRepository.findByStatus(status);
    }

    // Get low stock items
    public List<InventoryItem> getLowStockItems(int threshold) {
        return inventoryRepository.findByQuantityLessThanEqual(threshold);
    }
}