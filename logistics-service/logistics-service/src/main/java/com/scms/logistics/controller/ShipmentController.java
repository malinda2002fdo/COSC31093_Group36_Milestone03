package com.scms.logistics.controller;

import com.scms.logistics.model.Shipment;
import com.scms.logistics.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    @Autowired
    private ShipmentService shipmentService;

    // GET all shipments
    @GetMapping
    public List<Shipment> getAllShipments() {
        return shipmentService.getAllShipments();
    }

    // GET shipment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Shipment> getShipmentById(@PathVariable Long id) {
        return shipmentService.getShipmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - create new shipment
    @PostMapping
    public Shipment createShipment(@RequestBody Shipment shipment) {
        return shipmentService.createShipment(shipment);
    }

    // PUT - update shipment
    @PutMapping("/{id}")
    public ResponseEntity<Shipment> updateShipment(@PathVariable Long id, @RequestBody Shipment shipment) {
        return ResponseEntity.ok(shipmentService.updateShipment(id, shipment));
    }

    // DELETE - delete shipment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShipment(@PathVariable Long id) {
        shipmentService.deleteShipment(id);
        return ResponseEntity.noContent().build();
    }

    // GET shipments by supplier
    @GetMapping("/supplier/{supplierId}")
    public List<Shipment> getShipmentsBySupplier(@PathVariable Long supplierId) {
        return shipmentService.getShipmentsBySupplierId(supplierId);
    }

    // GET shipments by status
    @GetMapping("/status/{status}")
    public List<Shipment> getShipmentsByStatus(@PathVariable String status) {
        return shipmentService.getShipmentsByStatus(status);
    }

    // GET shipments by carrier
    @GetMapping("/carrier/{carrierName}")
    public List<Shipment> getShipmentsByCarrier(@PathVariable String carrierName) {
        return shipmentService.getShipmentsByCarrier(carrierName);
    }

    // GET shipment by tracking number
    @GetMapping("/track/{trackingNumber}")
    public Shipment trackShipment(@PathVariable String trackingNumber) {
        return shipmentService.trackShipment(trackingNumber);
    }

    // GET shipments by destination
    @GetMapping("/destination/{destination}")
    public List<Shipment> getShipmentsByDestination(@PathVariable String destination) {
        return shipmentService.getShipmentsByDestination(destination);
    }
}