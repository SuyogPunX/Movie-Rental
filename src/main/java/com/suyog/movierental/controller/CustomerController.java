package com.suyog.movierental.controller;

import com.suyog.movierental.service.CustomerService;
import com.suyog.movierental.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@CrossOrigin("http://localhost:8080")
public class CustomerController {
    @Autowired
    CustomerService customerService;

    @PostMapping
    public Customer createCustomer(@RequestBody  Customer customer){
        return customerService.saveCustomer(customer);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable long id,@RequestBody Customer customer){
        return customerService.updateCustomer(id,customer);
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable long id){
        customerService.deleteCustomer(id);
    }

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable long id){
        return customerService.getCustomerById(id);
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/email")
    public List<Customer> getCustomerByEmail(@RequestParam String email) {
        return customerService.getCustomerByEmail(email);
    }
}

