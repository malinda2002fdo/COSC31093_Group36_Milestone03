package com.scms.order.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "purchase_orders")
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long supplierId;
    private String supplierName;
    private String itemName;
    private int quantity;
    private double totalAmount;
    private String status;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private String approvedBy;
    private String notes;
}