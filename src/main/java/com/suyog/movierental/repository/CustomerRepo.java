package com.suyog.movierental.repository;

import com.suyog.movierental.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CustomerRepo extends JpaRepository<Customer, Long> {
    boolean existsByEmail(String email);
    @Query("SELECT c FROM Customer c WHERE LOWER(c.email) LIKE LOWER(CONCAT('%', :email, '%'))")
    List<Customer> getCustomerByEmail(String email);
    @Query("SELECT c FROM Customer c LEFT JOIN c.rentals r GROUP BY c.id ORDER BY COUNT(r.id) DESC")
    List<Customer> getCustomersWithMostRentals();
}
