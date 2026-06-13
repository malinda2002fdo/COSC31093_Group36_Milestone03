package com.scms.logistics.repository;

import com.scms.logistics.model.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, Long> {

    // Find shipments by supplier
    List<Shipment> findBySupplierId(Long supplierId);

    // Find shipments by status
    List<Shipment> findByStatus(String status);

    // Find shipments by carrier
    List<Shipment> findByCarrierName(String carrierName);

    // Find shipment by tracking number
    Shipment findByTrackingNumber(String trackingNumber);

    // Find shipments by destination
    List<Shipment> findByDestination(String destination);
}