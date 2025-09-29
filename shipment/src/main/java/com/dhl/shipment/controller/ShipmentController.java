package com.dhl.shipment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhl.shipment.entity.ShipmentEntity;
import com.dhl.shipment.service.ShipmentService;

@RestController
@RequestMapping("/api/shipment")
public class ShipmentController {
	@Autowired

	private final ShipmentService shipmentService;

	public ShipmentController(ShipmentService shipmentService) {
		this.shipmentService = shipmentService;
	}

	@PostMapping("/create")
	public ShipmentEntity createShipment(@RequestBody ShipmentEntity shipment) {
		return shipmentService.saveShipment(shipment);
	}

	@GetMapping("/id")
	public ShipmentEntity getShipment(@PathVariable Long id) {
		return shipmentService.getShipment(id);
	}

	@PutMapping("/id")
	public ShipmentEntity updateShipment(@PathVariable Long id, @RequestBody ShipmentEntity shipment) {
		return shipmentService.updateShipment(id, shipment);
	}

	@DeleteMapping("/id")
	public String deleteShipment(@PathVariable Long id) {
		return shipmentService.deleteShipment(id);
	}
}
