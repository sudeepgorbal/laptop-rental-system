package com.lapease.rental.controller;

import com.lapease.rental.model.Laptop;
import com.lapease.rental.model.Rental;
import com.lapease.rental.repository.LaptopRepository;
import com.lapease.rental.repository.RentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import jakarta.servlet.http.HttpSession; 

import java.time.temporal.ChronoUnit;
import java.util.Optional;

@Controller
public class RentalController {
    
    // Inject the repositories needed to access and save data
    @Autowired
    private LaptopRepository laptopRepo;
    
    @Autowired
    private RentalRepository rentalRepo;
    
    // Method to handle the form submission from booking.html
    @PostMapping("/booking/confirm")
    public String confirmBooking(@ModelAttribute("rental") Rental rental, Model model, HttpSession session) {
        
        // --- 0. SECURITY CHECK: Ensure user is logged in ---
        if (session.getAttribute("isLoggedIn") == null || !(boolean)session.getAttribute("isLoggedIn")) {
            return "redirect:/login"; 
        }

        // 1. Fetch the Laptop details using the ID passed from the form
        Optional<Laptop> laptopOpt = laptopRepo.findById(rental.getLaptopId());
        
        if (laptopOpt.isEmpty()) {
            throw new IllegalArgumentException("Invalid laptop ID: Cannot confirm booking.");
        }
        
        Laptop laptop = laptopOpt.get();
        
        // --- NEW 1. STOCK CHECK ---
        if (laptop.getQuantityInStock() <= 0) {
            model.addAttribute("error", "Sorry, this laptop is currently out of stock.");
            model.addAttribute("laptop", laptop); 
            model.addAttribute("rental", rental);
            return "booking"; 
        }

        // 2. Calculate rental duration and total cost
        long days = ChronoUnit.DAYS.between(rental.getStartDate(), rental.getEndDate()) + 1;
        
        // --- DATE VALIDATION ---
        if (days <= 0) {
            model.addAttribute("error", "Rental End Date must be after the Start Date.");
            model.addAttribute("laptop", laptop);
            model.addAttribute("rental", rental); 
            return "booking"; 
        }
        // --- END DATE VALIDATION ---

        int totalCost = (int) (days * laptop.getDailyRentInRupees());
        
        // --- NEW: Calculate Dynamic Security Deposit ---
        int calculatedDeposit = Math.max(500, laptop.getDailyRentInRupees() * 2);

        // 3. Set derived fields on the Rental object before saving
        rental.setLaptopName(laptop.getName());
        rental.setTotalCost(totalCost);
        rental.setSecurityDepositAmount(calculatedDeposit); 
        
        // --- SET NEW REALISM FIELDS ---
        rental.setIdentityVerified(false); // Default: Admin must verify ID upon delivery
        
        // SET USER AND RENTAL STATUS
        rental.setUserEmail((String) session.getAttribute("userEmail"));
        rental.setStatus("Active"); 
        
        // NEW: SET INITIAL DELIVERY STATUS
        rental.setDeliveryStatus("Pending"); // Initial status after booking confirmation
        
        // 4. Save the complete rental record to the database
        Rental savedRental = rentalRepo.save(rental);
        
        // 5. DECREMENT STOCK
        laptop.setQuantityInStock(laptop.getQuantityInStock() - 1);
        laptopRepo.save(laptop);
        
        // 6. Pass the saved booking object to the confirmation page
        model.addAttribute("booking", savedRental);
        
        return "booking-confirmation"; // Maps to booking-confirmation.html
    }
}