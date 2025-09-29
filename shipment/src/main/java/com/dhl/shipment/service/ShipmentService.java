package com.dhl.shipment.service;

import org.springframework.stereotype.Service;
import com.dhl.shipment.entity.ShipmentEntity;
import com.dhl.shipment.repo.ShipmentRepository;

@Service
public class ShipmentService {
    private final ShipmentRepository shipmentRepository;

    public ShipmentService(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    public ShipmentEntity saveShipment(ShipmentEntity shipment) {
        return shipmentRepository.save(shipment);
    }

    public ShipmentEntity getShipment(Long id) {
        return shipmentRepository.findById(id).orElse(null);
    }

    public ShipmentEntity updateShipment(Long id, ShipmentEntity updatedShipment) {
        return shipmentRepository.findById(id).map(s -> {
            s.setTrackingNumber(updatedShipment.getTrackingNumber());
            s.setStatus(updatedShipment.getStatus());
            return shipmentRepository.save(s);
        }).orElse(null);
    }

    public String deleteShipment(Long id) {
        shipmentRepository.deleteById(id);
        return "Shipment deleted with id: " + id;
    }
}