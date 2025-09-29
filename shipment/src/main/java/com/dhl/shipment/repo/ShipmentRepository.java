package com.dhl.shipment.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhl.shipment.entity.ShipmentEntity;

public interface ShipmentRepository extends JpaRepository<ShipmentEntity, Long> {


}
