package org.example.java_spring_gestion_aeroport.entities;

import jakarta.persistence.*;
import org.example.java_spring_gestion_aeroport.entities.fiscal.Fiscal;


import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private LocalDateTime date;
    @Column(nullable = false)
    private double amount;

    @ManyToOne
    @JoinColumn(name = "buyer_fiscal_id", nullable = false)
    private Fiscal buyerFiscal;

    @ManyToOne
    @JoinColumn(name = "seller_fiscal_id", nullable = false)
    private Fiscal sellerFiscal;


    public Transaction() {
    }

    public Transaction(LocalDateTime date, double amount, Fiscal buyerFiscal, Fiscal sellerFiscal) {
        this.date = date;
        this.amount = amount;
        this.buyerFiscal = buyerFiscal;
        this.sellerFiscal = sellerFiscal;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Fiscal getBuyerFiscal() {
        return buyerFiscal;
    }

    public void setBuyerFiscal(Fiscal buyerFiscal) {
        this.buyerFiscal = buyerFiscal;
    }

    public Fiscal getSellerFiscal() {
        return sellerFiscal;
    }

    public void setSellerFiscal(Fiscal sellerFiscal) {
        this.sellerFiscal = sellerFiscal;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Transaction that)) return false;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", date=" + date +
                ", amount=" + amount +
                ", buyerFiscal=" + buyerFiscal +
                ", sellerFiscal=" + sellerFiscal +
                '}';
    }
}
