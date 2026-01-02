package com.tcs.repository;



import com.tcs.entity.Payment;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    List<Payment> findByAccountId(Integer accountId);

    List<Payment> findByPaymentStatus(String paymentStatus);
}
