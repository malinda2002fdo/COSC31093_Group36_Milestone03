package com.scms.logistics.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "shipments")
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long supplierId;
    private String supplierName;
    private String itemName;
    private int quantity;
    private String carrierName;
    private String trackingNumber;
    private String origin;
    private String destination;
    private LocalDate shipmentDate;
    private LocalDate expectedDeliveryDate;
    private double freightCost;
    private String status;
    private String notes;
}