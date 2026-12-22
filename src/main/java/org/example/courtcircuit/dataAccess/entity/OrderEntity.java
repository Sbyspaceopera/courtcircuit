package org.example.courtcircuit.dataAccess.entity;

import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "customer_order")
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "creation_time")
    private OffsetDateTime creationTime;

    @Column(name = "payment_status")
    private String paymentStatus;

    @Column(name = "payment_reference")
    private String paymentReference;

    @Column(name = "payment_date")
    private OffsetDateTime paymentDate;

    @Column(name = "recipient_first_name")
    private String recipientFirstName;

    @Column(name = "recipient_last_name")
    private String recipientLastName;

    @Column(name = "delivery_street_name")
    private String deliveryStreetName;

    @Column(name = "delivery_num_in_street")
    private String deliveryNumInStreet;

    @Column(name = "delivery_box")
    private String deliveryBox;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientEntity client;

    @ManyToOne
    @JoinColumn(name = "delivery_locality_id")
    private LocalityEntity deliveryLocality;

    public OrderEntity() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public OffsetDateTime getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(OffsetDateTime creationTime) {
        this.creationTime = creationTime;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }

    public OffsetDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(OffsetDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getRecipientFirstName() {
        return recipientFirstName;
    }

    public void setRecipientFirstName(String recipientFirstName) {
        this.recipientFirstName = recipientFirstName;
    }

    public String getRecipientLastName() {
        return recipientLastName;
    }

    public void setRecipientLastName(String recipientLastName) {
        this.recipientLastName = recipientLastName;
    }

    public String getDeliveryStreetName() {
        return deliveryStreetName;
    }

    public void setDeliveryStreetName(String deliveryStreetName) {
        this.deliveryStreetName = deliveryStreetName;
    }

    public String getDeliveryNumInStreet() {
        return deliveryNumInStreet;
    }

    public void setDeliveryNumInStreet(String deliveryNumInStreet) {
        this.deliveryNumInStreet = deliveryNumInStreet;
    }

    public String getDeliveryBox() {
        return deliveryBox;
    }

    public void setDeliveryBox(String deliveryBox) {
        this.deliveryBox = deliveryBox;
    }

    public ClientEntity getClient() {
        return client;
    }

    public void setClient(ClientEntity client) {
        this.client = client;
    }

    public LocalityEntity getDeliveryLocality() {
        return deliveryLocality;
    }

    public void setDeliveryLocality(LocalityEntity deliveryLocality) {
        this.deliveryLocality = deliveryLocality;
    }
}
