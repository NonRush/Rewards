package com.retailer.rewards.Entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "orders")
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Long price;
    @Column
    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "user_id")
    //@JsonIgnoreProperties("orders")//prevent endless loop
    private User user;

    public Orders(Long id, Long price, LocalDate date, User user) {
        this.id = id;
        this.price = price;
        this.date = date;
        this.user = user;
    }

    public Orders(){
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
