package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "delivery")
public class Delivery {

    // Delivery ID must be provided manually — NOT auto-generated
    @Id
    @Column(name = "delivery_id", nullable = false)
    private String deliveryId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "delivery_date", nullable = false)
    private LocalDate date;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "sender_address", length = 255)
    private String senderAddress;

    @Column(name = "receiver_address", length = 255)
    private String receiverAddress;

    @Column(name = "contact_number", length = 15)
    private String contactNumber;

    @Column(name = "weight_kg")
    private Double weightKg;

    // ──────────────────────────────────────────
    // Constructors
    // ──────────────────────────────────────────
    public Delivery() {}

    public Delivery(String deliveryId, String name, LocalDate date, String status,
                    String senderAddress, String receiverAddress,
                    String contactNumber, Double weightKg) {
        this.deliveryId      = deliveryId;
        this.name            = name;
        this.date            = date;
        this.status          = status;
        this.senderAddress   = senderAddress;
        this.receiverAddress = receiverAddress;
        this.contactNumber   = contactNumber;
        this.weightKg        = weightKg;
    }

    // ──────────────────────────────────────────
    // Getters & Setters
    // ──────────────────────────────────────────
    public String getDeliveryId() { return deliveryId; }
    public void setDeliveryId(String deliveryId) { this.deliveryId = deliveryId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSenderAddress() { return senderAddress; }
    public void setSenderAddress(String senderAddress) { this.senderAddress = senderAddress; }

    public String getReceiverAddress() { return receiverAddress; }
    public void setReceiverAddress(String receiverAddress) { this.receiverAddress = receiverAddress; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public Double getWeightKg() { return weightKg; }
    public void setWeightKg(Double weightKg) { this.weightKg = weightKg; }

    @Override
    public String toString() {
        return "Delivery{" +
               "deliveryId='"      + deliveryId      + '\'' +
               ", name='"          + name            + '\'' +
               ", date="           + date            +
               ", status='"        + status          + '\'' +
               ", senderAddress='" + senderAddress   + '\'' +
               ", receiverAddress='"+ receiverAddress + '\'' +
               ", contactNumber='" + contactNumber   + '\'' +
               ", weightKg="       + weightKg        +
               '}';
    }
}
