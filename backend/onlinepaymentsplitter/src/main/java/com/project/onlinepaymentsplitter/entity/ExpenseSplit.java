package com.project.onlinepaymentsplitter.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "expense_splits")
public class ExpenseSplit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "expense_id")
    private int expenseId;

    @Column(name = "participant_user_id")
    private int participantUserId;

    @Column(name = "amount_owed")
    private BigDecimal amountOwed;

    @Column(name = "is_settled")
    private Boolean isSettled;

    @Version
    private Long version;

    public ExpenseSplit() {
        super();
    }

    public ExpenseSplit(int expenseId, int participantUserId, BigDecimal amountOwed, Boolean isSettled) {
        this.expenseId = expenseId;
        this.participantUserId = participantUserId;
        this.amountOwed = amountOwed;
        this.isSettled = isSettled;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(int expenseId) {
        this.expenseId = expenseId;
    }

    public int getParticipantUserId() {
        return participantUserId;
    }

    public void setParticipantUserId(int participantUserId) {
        this.participantUserId = participantUserId;
    }

    public BigDecimal getAmountOwed() {
        return amountOwed;
    }

    public void setAmountOwed(BigDecimal amountOwed) {
        this.amountOwed = amountOwed;
    }

    public Boolean getIsSettled() {
        return isSettled;
    }

    public void setIsSettled(Boolean isSettled) {
        this.isSettled = isSettled;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }
}