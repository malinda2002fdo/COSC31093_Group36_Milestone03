package com.scms.order.repository;

import com.scms.order.model.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {

    // Find orders by supplier
    List<PurchaseOrder> findBySupplierId(Long supplierId);

    // Find orders by status
    List<PurchaseOrder> findByStatus(String status);

    // Find orders by approved by
    List<PurchaseOrder> findByApprovedBy(String approvedBy);
}