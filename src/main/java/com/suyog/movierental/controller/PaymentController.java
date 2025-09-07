package com.suyog.movierental.controller;

import com.suyog.movierental.model.Payment;
import com.suyog.movierental.repository.PaymentRepo;
import com.suyog.movierental.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@CrossOrigin("http://localhost:8080")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private PaymentRepo paymentRepo;
    @PostMapping("/{rentalId}")
    public Payment makePayment(
            @PathVariable Long rentalId,
            @RequestParam double amount) {
        return paymentService.makePayment(rentalId, amount);
    }


    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }

    @GetMapping("/customer/{customerId}")
    public List<Payment> getPaymentsByCustomerId(@PathVariable Long customerId) {
        return paymentService.getPaymentsByCustomerId(customerId);
    }

    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/total-revenue")
    public Double getTotalRevenue() {
        return paymentService.getTotalRevenue();
    }
}
