package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    /**
     * Adds a new delivery.
     * Validates that the Delivery ID is present and not already taken.
     */
    @Override
    public String addDelivery(Delivery delivery) {
        // Guard: Delivery ID must not be null or blank
        if (delivery.getDeliveryId() == null || delivery.getDeliveryId().isBlank()) {
            return "Delivery ID must be provided and cannot be null or empty.";
        }

        // Guard: Duplicate ID check
        if (deliveryRepository.existsById(delivery.getDeliveryId())) {
            return "Delivery with ID '" + delivery.getDeliveryId() + "' already exists.";
        }

        deliveryRepository.save(delivery);
        return "Delivery added successfully with ID: " + delivery.getDeliveryId();
    }

    /**
     * Deletes an existing delivery by its ID.
     */
    @Override
    public String deleteDelivery(String deliveryId) {
        if (deliveryId == null || deliveryId.isBlank()) {
            return "Delivery ID must be provided for deletion.";
        }

        if (!deliveryRepository.existsById(deliveryId)) {
            return "Delivery with ID '" + deliveryId + "' not found.";
        }

        deliveryRepository.deleteById(deliveryId);
        return "Delivery with ID '" + deliveryId + "' deleted successfully.";
    }
}
