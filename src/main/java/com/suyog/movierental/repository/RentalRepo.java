package com.suyog.movierental.repository;

import com.suyog.movierental.model.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RentalRepo extends JpaRepository<Rental, Long> {
    
    List<Rental> getRentalsByCustomerId(Long customerId);

    @Query("SELECT r FROM Rental r WHERE r.rentalDate<CURRENT_DATE or r.returnDate IS NULL")
    List<Rental> getOverDueRentals();
    @Query("SELECT r FROM Rental r WHERE r.returned = FALSE")
    List<Rental> getUnReturnedRentals();
}
