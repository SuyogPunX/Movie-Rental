package com.suyog.movierental.service;

import com.suyog.movierental.model.Payment;

import java.util.List;

public interface PaymentService {
    Payment makePayment(Long rentalId, double amount);

    Payment getPaymentById(Long id);

    List<Payment> getPaymentsByCustomerId(Long customerId);

    List<Payment> getAllPayments();

    Double getTotalRevenue();
}
