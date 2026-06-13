package com.scms.logistics.service;

import com.scms.logistics.model.Shipment;
import com.scms.logistics.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    // Get all shipments
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    // Get shipment by ID
    public Optional<Shipment> getShipmentById(Long id) {
        return shipmentRepository.findById(id);
    }

    // Create new shipment
    public Shipment createShipment(Shipment shipment) {
        return shipmentRepository.save(shipment);
    }

    // Update shipment
    public Shipment updateShipment(Long id, Shipment updatedShipment) {
        updatedShipment.setId(id);
        return shipmentRepository.save(updatedShipment);
    }

    // Delete shipment
    public void deleteShipment(Long id) {
        shipmentRepository.deleteById(id);
    }

    // Get shipments by supplier
    public List<Shipment> getShipmentsBySupplierId(Long supplierId) {
        return shipmentRepository.findBySupplierId(supplierId);
    }

    // Get shipments by status
    public List<Shipment> getShipmentsByStatus(String status) {
        return shipmentRepository.findByStatus(status);
    }

    // Get shipments by carrier
    public List<Shipment> getShipmentsByCarrier(String carrierName) {
        return shipmentRepository.findByCarrierName(carrierName);
    }

    // Track shipment by tracking number
    public Shipment trackShipment(String trackingNumber) {
        return shipmentRepository.findByTrackingNumber(trackingNumber);
    }

    // Get shipments by destination
    public List<Shipment> getShipmentsByDestination(String destination) {
        return shipmentRepository.findByDestination(destination);
    }
}