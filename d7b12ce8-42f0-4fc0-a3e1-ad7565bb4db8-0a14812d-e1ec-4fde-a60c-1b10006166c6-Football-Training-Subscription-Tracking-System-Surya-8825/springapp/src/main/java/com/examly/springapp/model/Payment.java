package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;
    private String status;

    @OneToOne
    private Membership membership;

    public Payment() {}

    public Payment(double amount, String status, Membership membership) {
        this.amount = amount;
        this.status = status;
        this.membership = membership;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Membership getMembership() { return membership; }
    public void setMembership(Membership membership) {
        this.membership = membership;
    }
}
