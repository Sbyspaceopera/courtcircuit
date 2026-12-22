package org.example.courtcircuit.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    // Values allowed by the database
    public static final String PENDING = "PENDING";
    public static final String PAID = "PAID";

    private Integer id;
    private OffsetDateTime creationTime;
    private String paymentStatus;
    private String paymentReference;
    private OffsetDateTime paymentDate;
    private String recipientFirstName;
    private String recipientLastName;
    private String deliveryStreetName;
    private String deliveryNumInStreet;
    private String deliveryBox;
    private Client client;
    private Locality deliveryLocality;
    private List<OrderLine> lines = new ArrayList<>();

    public Order() {
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (OrderLine line : lines) {
            total = total.add(line.getTotal());
        }

        return total;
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

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Locality getDeliveryLocality() {
        return deliveryLocality;
    }

    public void setDeliveryLocality(Locality deliveryLocality) {
        this.deliveryLocality = deliveryLocality;
    }

    public List<OrderLine> getLines() {
        return lines;
    }

    public void setLines(List<OrderLine> lines) {
        this.lines = lines;
    }
}
