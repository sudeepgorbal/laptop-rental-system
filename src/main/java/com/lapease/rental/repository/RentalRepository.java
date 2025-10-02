package com.lapease.rental.repository;

import com.lapease.rental.model.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    // NEW METHOD: Spring Data JPA will automatically implement this query:
    // SELECT * FROM Rental WHERE user_email = ?
    List<Rental> findByUserEmail(String userEmail); 
}