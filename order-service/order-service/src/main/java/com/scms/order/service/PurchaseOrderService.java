package com.scms.order.service;

import com.scms.order.model.PurchaseOrder;
import com.scms.order.repository.PurchaseOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseOrderService {

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    // Get all orders
    public List<PurchaseOrder> getAllOrders() {
        return purchaseOrderRepository.findAll();
    }

    // Get order by ID
    public Optional<PurchaseOrder> getOrderById(Long id) {
        return purchaseOrderRepository.findById(id);
    }

    // Create new order
    public PurchaseOrder createOrder(PurchaseOrder order) {
        return purchaseOrderRepository.save(order);
    }

    // Update order
    public PurchaseOrder updateOrder(Long id, PurchaseOrder updatedOrder) {
        updatedOrder.setId(id);
        return purchaseOrderRepository.save(updatedOrder);
    }

    // Delete order
    public void deleteOrder(Long id) {
        purchaseOrderRepository.deleteById(id);
    }

    // Get orders by supplier
    public List<PurchaseOrder> getOrdersBySupplierId(Long supplierId) {
        return purchaseOrderRepository.findBySupplierId(supplierId);
    }

    // Get orders by status
    public List<PurchaseOrder> getOrdersByStatus(String status) {
        return purchaseOrderRepository.findByStatus(status);
    }

    // Get orders by approved by
    public List<PurchaseOrder> getOrdersByApprovedBy(String approvedBy) {
        return purchaseOrderRepository.findByApprovedBy(approvedBy);
    }
}