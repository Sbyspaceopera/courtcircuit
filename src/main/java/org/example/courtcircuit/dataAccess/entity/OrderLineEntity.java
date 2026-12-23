// Written by claude opus 5.5 based on the DB and model
package org.example.courtcircuit.dataAccess.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "order_line")
public class OrderLineEntity {
    @EmbeddedId
    private OrderLineId id;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "price_at_the_time")
    private BigDecimal priceAtTheTime;

    @Column(name = "name_at_the_time")
    private String nameAtTheTime;

    public OrderLineEntity() {
    }

    public OrderLineId getId() {
        return id;
    }

    public void setId(OrderLineId id) {
        this.id = id;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPriceAtTheTime() {
        return priceAtTheTime;
    }

    public void setPriceAtTheTime(BigDecimal priceAtTheTime) {
        this.priceAtTheTime = priceAtTheTime;
    }

    public String getNameAtTheTime() {
        return nameAtTheTime;
    }

    public void setNameAtTheTime(String nameAtTheTime) {
        this.nameAtTheTime = nameAtTheTime;
    }
}
