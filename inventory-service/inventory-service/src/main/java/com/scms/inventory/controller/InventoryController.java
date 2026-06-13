package com.scms.inventory.controller;

import com.scms.inventory.model.InventoryItem;
import com.scms.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    // GET all inventory items
    @GetMapping
    public List<InventoryItem> getAllItems() {
        return inventoryService.getAllItems();
    }

    // GET item by ID
    @GetMapping("/{id}")
    public ResponseEntity<InventoryItem> getItemById(@PathVariable Long id) {
        return inventoryService.getItemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - add new inventory item
    @PostMapping
    public InventoryItem createItem(@RequestBody InventoryItem item) {
        return inventoryService.createItem(item);
    }

    // PUT - update inventory item
    @PutMapping("/{id}")
    public ResponseEntity<InventoryItem> updateItem(@PathVariable Long id, @RequestBody InventoryItem item) {
        return ResponseEntity.ok(inventoryService.updateItem(id, item));
    }

    // DELETE - remove inventory item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        inventoryService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }

    // GET items by supplier
    @GetMapping("/supplier/{supplierId}")
    public List<InventoryItem> getItemsBySupplier(@PathVariable Long supplierId) {
        return inventoryService.getItemsBySupplierId(supplierId);
    }

    // GET items by category
    @GetMapping("/category/{category}")
    public List<InventoryItem> getItemsByCategory(@PathVariable String category) {
        return inventoryService.getItemsByCategory(category);
    }

    // GET items by status
    @GetMapping("/status/{status}")
    public List<InventoryItem> getItemsByStatus(@PathVariable String status) {
        return inventoryService.getItemsByStatus(status);
    }

    // GET low stock items
    @GetMapping("/lowstock/{threshold}")
    public List<InventoryItem> getLowStockItems(@PathVariable int threshold) {
        return inventoryService.getLowStockItems(threshold);
    }
}