package com.suyog.movierental.serviceimp;

import com.suyog.movierental.model.Customer;
import com.suyog.movierental.model.Movie;
import com.suyog.movierental.model.Rental;
import com.suyog.movierental.repository.RentalRepo;
import com.suyog.movierental.service.CustomerService;
import com.suyog.movierental.service.MovieService;
import com.suyog.movierental.service.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
@Service
public class RentalServiceImp implements RentalService {
    @Autowired
    private RentalRepo rentalRepo;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private MovieService movieService;
    @Override
    public Rental rentMovie(Rental rentRequest) {
        if(rentRequest == null || rentRequest.getCustomer() == null || rentRequest.getMovie() == null || rentRequest.getReturnDate() == null) {
            throw new IllegalArgumentException("Rental request, customer, movie, and return date must not be null.");
        }
        Long customerId = rentRequest.getCustomer().getId();
        Long movieId = rentRequest.getMovie().getId();
        if(customerId == null || movieId == null) {
            throw new IllegalArgumentException(" customer, movie must not be null.");
        }
        Customer customer = customerService.getCustomerById(customerId);
        Movie movie=movieService.getMovieById(movieId);
        LocalDate rentalDate = LocalDate.now();
        LocalDate returnDate = rentRequest.getReturnDate();

        long days = ChronoUnit.DAYS.between(rentalDate,returnDate);
        if(days <= 0) {
            throw new RuntimeException("Return date must be after rental date.");
        }

        double dailyRate=movie.getRentalPrice();
        if(dailyRate<=0){
            throw new RuntimeException("Daily price must be greater than zero.");
        }
        double totalAmount=dailyRate*days;

        rentRequest.setCustomer(customer);
        rentRequest.setMovie(movie);
        rentRequest.setRentalDate(rentalDate);
        rentRequest.setTotalAmount(totalAmount);
        return rentalRepo.save(rentRequest);
    }

    @Override
    public Rental getRentalById(Long rentalId) {
        if(rentalId<=0){
            throw new IllegalArgumentException("Invalid rental id");
        }
        return rentalRepo.findById(rentalId).orElseThrow(() -> new IllegalArgumentException("Rental not found with id " + rentalId));
    }

    @Override
    public List<Rental> getAllRentals() {
        List<Rental> rentals = rentalRepo.findAll();
        if(rentals.isEmpty()) {
            throw new IllegalArgumentException("No Rentals found.");
        }
        return rentals;
    }

    @Override
    public List<Rental> getRentalsByCustomerId(Long customerId) {
        if(customerId<=0){
            throw new IllegalArgumentException("Invalid customer id");
        }
        List<Rental> rentals=rentalRepo.getRentalsByCustomerId(customerId);
        if(rentals.isEmpty()) {
            throw new IllegalArgumentException("No Rentals found.");
        }
        return rentals;
    }

    @Override
    public List<Rental> getOverdueRentals() {
        return rentalRepo.getOverDueRentals();

    }

    @Override
    public List<Rental> getUnreturnedRentals() {
        List<Rental> unReturnedRentals=rentalRepo.getUnReturnedRentals();
        if(unReturnedRentals.isEmpty()) {
            throw new IllegalArgumentException("No  Unreturned Rentals found.");
        }
        return unReturnedRentals;
    }
}
