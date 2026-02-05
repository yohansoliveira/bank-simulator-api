package com.yohan.banksimulatorapi.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;
    private BigDecimal balance = BigDecimal.ZERO;

    @ManyToOne
    private Client client;

    public Long getId() { return id; }
    public String getNumber() { return number; }
    public BigDecimal getBalance() { return balance; }
    public Client getClient() { return client; }

    public void setNumber(String number) { this.number = number; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public void setClient(Client client) { this.client = client; }
}
