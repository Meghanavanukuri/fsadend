package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    // ──────────────────────────────────────────────────────────────
    //  POST  /api/delivery/add
    //  Body  : JSON representation of a Delivery object
    //  Note  : deliveryId MUST be supplied in the request body
    // ──────────────────────────────────────────────────────────────
    @PostMapping("/add")
    public ResponseEntity<String> addDelivery(@RequestBody Delivery delivery) {
        // Basic null-body guard
        if (delivery == null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Request body cannot be null.");
        }

        String result = deliveryService.addDelivery(delivery);

        // Return 201 Created on success, 400 Bad Request otherwise
        if (result.startsWith("Delivery added")) {
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
    }

    // ──────────────────────────────────────────────────────────────
    //  DELETE  /api/delivery/delete/{deliveryId}
    //  Path variable: the ID of the delivery to remove
    // ──────────────────────────────────────────────────────────────
    @DeleteMapping("/delete/{deliveryId}")
    public ResponseEntity<String> deleteDelivery(@PathVariable String deliveryId) {
        String result = deliveryService.deleteDelivery(deliveryId);

        if (result.startsWith("Delivery with ID") && result.endsWith("deleted successfully.")) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }
    }
}
