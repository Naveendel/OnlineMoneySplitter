package com.project.onlinepaymentsplitter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.onlinepaymentsplitter.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {
}