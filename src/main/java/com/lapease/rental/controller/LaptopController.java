package com.lapease.rental.controller;

import com.lapease.rental.model.Laptop;
import com.lapease.rental.model.Rental;
import com.lapease.rental.repository.LaptopRepository;
import com.lapease.rental.repository.RentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
public class LaptopController {

    @Autowired
    private LaptopRepository laptopRepo;
    
    @Autowired
    private RentalRepository rentalRepo; 

    // --- PUBLIC METHODS (Browse & Booking) ---

    @GetMapping("/browse")
    public String viewBrowsePage(Model model) {
        List<Laptop> listLaptops = laptopRepo.findAll();
        model.addAttribute("listLaptops", listLaptops);
        return "browse";
    }

    @GetMapping("/booking/{id}")
    public String showBookingForm(Model model, @PathVariable(value = "id") Long laptopId) {
        Laptop laptop = laptopRepo.findById(laptopId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid laptop ID: " + laptopId));

        model.addAttribute("laptop", laptop);
        
        Rental rental = new Rental();
        rental.setLaptopId(laptopId); 
        model.addAttribute("rental", rental); 
        
        return "booking";
    }

    // --- ADMIN METHODS (CRUD & Rental Management) ---
    
    private boolean isAdmin(HttpSession session) {
        Boolean isAdmin = (Boolean) session.getAttribute("isAdmin");
        return isAdmin != null && isAdmin;
    }

    // 1. ADMIN DASHBOARD HOME (Read All Laptops for Management)
    @GetMapping("/admin/laptops")
    public String viewAdminLaptops(Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        
        List<Laptop> listLaptops = laptopRepo.findAll();
        model.addAttribute("listLaptops", listLaptops);
        return "admin_laptops";
    }
    
    // 2. SHOW FORM TO ADD NEW LAPTOP
    @GetMapping("/admin/laptops/new")
    public String showNewLaptopForm(Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("laptop", new Laptop());
        model.addAttribute("pageTitle", "Add New Laptop"); 
        return "admin_laptop_form"; 
    }
    
    // 3. SHOW FORM TO EDIT EXISTING LAPTOP
    @GetMapping("/admin/laptops/edit/{id}")
    public String showEditLaptopForm(@PathVariable(value = "id") Long id, Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        Laptop laptop = laptopRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid laptop ID:" + id));
        model.addAttribute("laptop", laptop);
        model.addAttribute("pageTitle", "Edit Laptop (ID: " + id + ")");
        return "admin_laptop_form"; 
    }

    // 4. HANDLE SAVING THE LAPTOP (CREATE/UPDATE)
    @PostMapping("/admin/laptops/save")
    public String saveLaptop(@ModelAttribute("laptop") Laptop laptop, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        laptopRepo.save(laptop);
        return "redirect:/admin/laptops";
    }

    // 5. HANDLE DELETION
    @GetMapping("/admin/laptops/delete/{id}")
    public String deleteLaptop(@PathVariable(value = "id") Long id, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        laptopRepo.deleteById(id);
        return "redirect:/admin/laptops";
    }

    // 6. ADMIN RENTAL HISTORY VIEW (All Rentals)
    @GetMapping("/admin/rentals")
    public String viewAdminRentalHistory(Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login"; 
        }
        
        List<Rental> allRentals = rentalRepo.findAll();
        model.addAttribute("rentals", allRentals);
        
        return "admin_rentals"; 
    }

    // --- NEW REALISTIC LOGISTICS ACTIONS ---
    
    // 7. ACTION: Mark Identity as Verified (Physical Check Confirmation)
    @GetMapping("/admin/rentals/verify_id/{id}")
    public String markIdVerified(@PathVariable(value = "id") Long rentalId, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        
        Rental rental = rentalRepo.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid rental ID: " + rentalId));
        
        // Logical Gate: Only verify ID if the rental is Active and not already verified
        if (rental.getStatus().equals("Active") && !rental.isIdentityVerified()) {
            
            // 1. Update the identity verified flag
            rental.setIdentityVerified(true);
            
            // 2. Set Delivery Status to 'Delivered' upon successful ID verification
            rental.setDeliveryStatus("Delivered"); 
            
            rentalRepo.save(rental);
        }
        
        return "redirect:/admin/rentals";
    }
    
    // 8. ACTION: Mark as Out for Delivery (Simulates Dispatch)
    @GetMapping("/admin/rentals/ship/{id}")
    public String markOutForDelivery(@PathVariable(value = "id") Long rentalId, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login";
        }
        
        Rental rental = rentalRepo.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid rental ID: " + rentalId));
        
        // Logical Gate: Only ship if the item is currently Pending
        if (rental.getDeliveryStatus() != null && rental.getDeliveryStatus().equals("Pending")) {
            rental.setDeliveryStatus("Out for Delivery");
            rentalRepo.save(rental);
        }
        
        return "redirect:/admin/rentals";
    }
    
    // 9. HANDLE RETURN/STOCK INCREMENT (Rental Closure)
    @GetMapping("/admin/rentals/return/{id}")
    public String markAsReturned(@PathVariable(value = "id") Long rentalId, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login"; 
        }
        
        Rental rental = rentalRepo.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid rental ID: " + rentalId));

        // Logical Gate: Only process return if the item is currently "Active" and ID verified 
        if ("Active".equals(rental.getStatus()) && rental.isIdentityVerified()) { 
            
            // 1. Update Rental Status to final state
            rental.setStatus("Completed"); 
            
            // 2. Update Delivery Status to final state
            rental.setDeliveryStatus("Completed"); 
            
            rentalRepo.save(rental);

            // 3. Increment Stock
            Laptop laptop = laptopRepo.findById(rental.getLaptopId())
                    .orElseThrow(() -> new IllegalArgumentException("Laptop ID not found."));
            laptop.setQuantityInStock(laptop.getQuantityInStock() + 1);
            laptopRepo.save(laptop);
        }
        
        return "redirect:/admin/rentals";
    }

    // 10. ACTION: Cancel Rental (Due to Failed Verification/Customer Rejection)
    @GetMapping("/admin/rentals/cancel/{id}")
    public String cancelRental(@PathVariable(value = "id") Long rentalId, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/login"; 
        }
        
        Rental rental = rentalRepo.findById(rentalId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid rental ID: " + rentalId));

        // Logical Gate: Only cancel if the status is currently Active (Rented)
        if ("Active".equals(rental.getStatus())) {
            
            // 1. Update Rental Status
            rental.setStatus("CANCELED");
            
            // 2. Update Delivery Status
            rental.setDeliveryStatus("CANCELED"); 
            
            // 3. Log Reason (Simulating a quick preset reason for the Admin's manifest)
            rental.setCancellationReason("Failed physical ID verification or customer declined.");
            
            rentalRepo.save(rental);

            // 4. Increment Stock (make the laptop available again)
            Laptop laptop = laptopRepo.findById(rental.getLaptopId())
                    .orElseThrow(() -> new IllegalArgumentException("Laptop ID not found."));
            laptop.setQuantityInStock(laptop.getQuantityInStock() + 1);
            laptopRepo.save(laptop);
        }
        
        return "redirect:/admin/rentals";
    }
}