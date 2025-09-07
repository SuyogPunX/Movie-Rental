package com.suyog.movierental.service;

import com.suyog.movierental.model.Rental;

import java.util.List;

public interface RentalService {
    Rental rentMovie(Rental rentRequest);

    Rental getRentalById(Long rentalId);

    List<Rental> getAllRentals();

    List<Rental> getRentalsByCustomerId(Long customerId);

    List<Rental> getOverdueRentals();

    List<Rental> getUnreturnedRentals();
}
