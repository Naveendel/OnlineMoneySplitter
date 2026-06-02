package com.project.onlinepaymentsplitter.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "payer_user_id")
    private int payerUserId;

    @Column(name = "payee_user_id")
    private int payeeUserId;

    private BigDecimal amount;

    @Column(name = "settled_at")
    private LocalDateTime settledAt;

    @Version
    private Long version;

    public Payment() {
        super();
    }

    public Payment(int payerUserId, int payeeUserId, BigDecimal amount, LocalDateTime settledAt) {
        this.payerUserId = payerUserId;
        this.payeeUserId = payeeUserId;
        this.amount = amount;
        this.settledAt = settledAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPayerUserId() {
        return payerUserId;
    }

    public void setPayerUserId(int payerUserId) {
        this.payerUserId = payerUserId;
    }

    public int getPayeeUserId() {
        return payeeUserId;
    }

    public void setPayeeUserId(int payeeUserId) {
        this.payeeUserId = payeeUserId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getSettledAt() {
        return settledAt;
    }

    public void setSettledAt(LocalDateTime settledAt) {
        this.settledAt = settledAt;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }
}