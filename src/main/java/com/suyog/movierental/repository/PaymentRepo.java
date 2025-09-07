package com.suyog.movierental.repository;

import com.suyog.movierental.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepo extends JpaRepository<Payment, Long> {
    @Query("SELECT p FROM Payment p WHERE p.rental.customer.id = :customerId")
    List<Payment> getPaymentsByCustomerId(Long customerId);

    @Query("SELECT SUM(p.amount) FROM Payment p")
    Double getTotalRevenue();
}
