package com.suyog.movierental.controller;

import com.suyog.movierental.model.Rental;
import com.suyog.movierental.service.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rentals")
@CrossOrigin("http://localhost:8080")
public class RentalController {
    @Autowired
    private RentalService rentalService;

    @PostMapping("/rentmovie")
    public Rental rentMovie(@RequestBody Rental rentRequest) {
        return rentalService.rentMovie(rentRequest);
    }

    @GetMapping("/{rentalId}")
    public Rental getRentalById(@PathVariable Long rentalId) {
        return rentalService.getRentalById(rentalId);
    }

    @GetMapping
    public List<Rental> getAllRentals() {
        return rentalService.getAllRentals();
    }

    @GetMapping("/customer/{customerId}")
    public List<Rental> getRentalsByCustomerId(@PathVariable Long customerId) {
        return rentalService.getRentalsByCustomerId(customerId);
    }


    @GetMapping("/rentals/overdue")
    public ResponseEntity<?> getOverdueRentals() {
        List<Rental> overdueRentals = rentalService.getOverdueRentals();
        if (overdueRentals.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No overdue rentals found.");
        }
        return ResponseEntity.ok(overdueRentals);
    }


    @GetMapping("/unreturned")
    public List<Rental> getUnreturnedRentals() {
        return rentalService.getUnreturnedRentals();
    }
}
