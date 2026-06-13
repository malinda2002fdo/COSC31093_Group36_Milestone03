package com.scms.order.controller;

import com.scms.order.model.PurchaseOrder;
import com.scms.order.service.PurchaseOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    // GET all orders
    @GetMapping
    public List<PurchaseOrder> getAllOrders() {
        return purchaseOrderService.getAllOrders();
    }

    // GET order by ID
    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrder> getOrderById(@PathVariable Long id) {
        return purchaseOrderService.getOrderById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - create new order
    @PostMapping
    public PurchaseOrder createOrder(@RequestBody PurchaseOrder order) {
        return purchaseOrderService.createOrder(order);
    }

    // PUT - update order
    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrder> updateOrder(@PathVariable Long id, @RequestBody PurchaseOrder order) {
        return ResponseEntity.ok(purchaseOrderService.updateOrder(id, order));
    }

    // DELETE - cancel order
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        purchaseOrderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    // GET orders by supplier
    @GetMapping("/supplier/{supplierId}")
    public List<PurchaseOrder> getOrdersBySupplier(@PathVariable Long supplierId) {
        return purchaseOrderService.getOrdersBySupplierId(supplierId);
    }

    // GET orders by status
    @GetMapping("/status/{status}")
    public List<PurchaseOrder> getOrdersByStatus(@PathVariable String status) {
        return purchaseOrderService.getOrdersByStatus(status);
    }

    // GET orders by approved by
    @GetMapping("/approvedby/{approvedBy}")
    public List<PurchaseOrder> getOrdersByApprovedBy(@PathVariable String approvedBy) {
        return purchaseOrderService.getOrdersByApprovedBy(approvedBy);
    }
}