package com.suyog.movierental.serviceimp;

import com.suyog.movierental.model.Customer;
import com.suyog.movierental.repository.CustomerRepo;
import com.suyog.movierental.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class CustomerServiceImp implements CustomerService {
    @Autowired
    CustomerRepo customerRepo;
    @Override
    public Customer saveCustomer(Customer customer) {
        validateCustomerFields(customer);
        if(customerRepo.existsByEmail(customer.getEmail().trim())) {
            throw new IllegalArgumentException("A customer with the given email already exists.");
        }
        customer.setEmail(customer.getEmail().toLowerCase().trim());
        customer.setName(customer.getName().trim());
        return customerRepo.save(customer);
    }

    @Override
    public Customer updateCustomer(long id, Customer updatedCustomer) {
        if(id<=0){
            throw new IllegalArgumentException("Invalid customer ID.");
        }
        Customer existingCustomer = customerRepo.findById(id).orElseThrow(() -> new RuntimeException("A customer with the given ID does not exist."));

        if(!updatedCustomer.getName().trim().isEmpty()){
            existingCustomer.setName(capitalizeFirstLetter(updatedCustomer.getName().trim()));
        }
        if(!updatedCustomer.getEmail().trim().isEmpty()){
            String normalizedEmail =updatedCustomer.getEmail().toLowerCase().trim();
            if(!normalizedEmail.equals(existingCustomer.getEmail()) && customerRepo.existsByEmail(normalizedEmail)){
                throw new IllegalArgumentException("Email Already Exists.");
            }
            existingCustomer.setEmail(normalizedEmail);
        }
        if (updatedCustomer.getPhone() != null && !updatedCustomer.getPhone().trim().isEmpty()) {
            existingCustomer.setPhone(updatedCustomer.getPhone().trim());
        }

        if(updatedCustomer.getRentals()!=null && !updatedCustomer.getRentals().isEmpty()) {
            Set<Long> rentalIds = new HashSet<Long>();
            updatedCustomer.getRentals().forEach(rental -> {
                if(!rentalIds.add(rental.getId())) {
                    throw new IllegalArgumentException("Duplicate Rental ID."+rental.getId());
                }
            });
            existingCustomer.setRentals(updatedCustomer.getRentals());
        }

        return null;
    }


    @Override
    public void deleteCustomer(long id) {
        if(id<=0){
            throw new IllegalArgumentException("Invalid customer ID.");
        }
        if(!customerRepo.existsById(id)) {
            throw new IllegalArgumentException("A customer with the given id does not exist.");
        }
        customerRepo.deleteById(id);

    }

    @Override
    public Customer getCustomerById(long id) {
        if(id<=0){
            throw new IllegalArgumentException("Invalid customer ID.");
        }
        if(!customerRepo.existsById(id)) {
            throw new IllegalArgumentException("A customer with the given id does not exist.");
        }
        return customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("A customer with the given ID does not exist."));
    }

    @Override
    public List<Customer> getAllCustomers() {
        List<Customer> customers = customerRepo.findAll();
        if(customers.isEmpty()) {
            throw new IllegalArgumentException("No Customers found.");
        }
        return customers;
    }

    @Override
    public List<Customer> getCustomerByEmail(String email) {
        if(!StringUtils.hasText(email)) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        List<Customer> customers =customerRepo.getCustomerByEmail(email.toLowerCase().trim());
        if(customers.isEmpty()) {
            throw new IllegalArgumentException("A customer with the given email does not exist."+email);
        }
        return customers;
    }

    private void validateCustomerFields(Customer customer) {
        if (customer.getName() == null || customer.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }

        if (customer.getEmail() == null || customer.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer email cannot be empty.");
        }

        if (customer.getPhone() == null || customer.getPhone().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer phone number cannot be empty.");
        }
    }

    private String capitalizeFirstLetter(String input) {
        input = input.trim();
        return Character.toUpperCase(input.charAt(0)) + input.substring(1).toLowerCase();
    }

    @Override
    public List<Customer> getCustomersWithMostRentals() {
        List<Customer> topCustomers = customerRepo.getCustomersWithMostRentals();
        if (topCustomers.isEmpty()) {
            throw new RuntimeException("No top customers found.");
        }
        return topCustomers;
    }

}
