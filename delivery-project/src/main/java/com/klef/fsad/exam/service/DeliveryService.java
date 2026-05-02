package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;

public interface DeliveryService {

    /**
     * Add a new delivery record.
     * Delivery ID must be provided in the request body (not null / not blank).
     *
     * @param delivery the delivery object to persist
     * @return success / failure message
     */
    String addDelivery(Delivery delivery);

    /**
     * Delete a delivery by its ID.
     *
     * @param deliveryId the ID of the delivery to remove
     * @return success / failure message
     */
    String deleteDelivery(String deliveryId);
}
