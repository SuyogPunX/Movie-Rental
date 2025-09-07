package com.suyog.movierental.serviceimp;

import com.suyog.movierental.model.Payment;
import com.suyog.movierental.repository.PaymentRepo;
import com.suyog.movierental.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentServiceImp implements PaymentService {
    @Autowired
    private PaymentRepo paymentRepo;
    @Override
    public Payment makePayment(Long rentalId, double amount) {
        return null;
    }

    @Override
    public Payment getPaymentById(Long id) {
        if (id <=0) {
            throw new IllegalArgumentException("Invalid ID");
        }
        return paymentRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("No such payment found"));
    }

    @Override
    public List<Payment> getPaymentsByCustomerId(Long customerId) {
        if (customerId<=0) {
            throw new IllegalArgumentException("Invalid ID");
        }
        List<Payment> payments=paymentRepo.getPaymentsByCustomerId(customerId);
        if(payments.isEmpty()){
            throw new IllegalArgumentException("No such payment found");
        }
        return payments;
    }

    @Override
    public List<Payment> getAllPayments() {
        List<Payment> payments=paymentRepo.findAll();
        if(payments.isEmpty()){
            throw new IllegalArgumentException("No such payment found");
        }
        return payments;
    }

    @Override
    public Double getTotalRevenue() {
        return paymentRepo.getTotalRevenue();
    }
}
