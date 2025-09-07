package com.suyog.movierental.service;

import com.suyog.movierental.model.Customer;

import java.util.List;

public interface CustomerService {

    Customer saveCustomer(Customer customer);

    Customer updateCustomer(long id, Customer customer);

    void deleteCustomer(long id);

    Customer getCustomerById(long id);

    List<Customer> getAllCustomers();

    List<Customer> getCustomerByEmail(String email);

    List<Customer> getCustomersWithMostRentals();
}
