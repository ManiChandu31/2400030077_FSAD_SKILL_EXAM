package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    // Add Shipment
    public Shipment addShipment(Shipment shipment)
    {
        return shipmentRepository.save(shipment);
    }

    // Update Shipment
    public Shipment updateShipment(int id, Shipment shipment)
    {
        Shipment existingShipment = shipmentRepository.findById(id).orElse(null);

        if(existingShipment != null)
        {
            existingShipment.setName(shipment.getName());
            existingShipment.setDate(shipment.getDate());
            existingShipment.setStatus(shipment.getStatus());

            return shipmentRepository.save(existingShipment);
        }

        return null;
    }
}