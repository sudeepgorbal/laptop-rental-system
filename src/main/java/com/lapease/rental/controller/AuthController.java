package com.lapease.rental.controller;

import com.lapease.rental.model.User;
import com.lapease.rental.repository.UserRepository;
import com.lapease.rental.repository.RentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.security.crypto.password.PasswordEncoder;
import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private RentalRepository rentalRepo;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    // --- Signup Handlers ---
    @GetMapping("/signup")
    public String showRegistrationForm(Model model) {
        // Ensure an empty User object is always present for form binding
        if (!model.containsAttribute("user")) {
            model.addAttribute("user", new User());
        }
        return "signup";
    }

    @PostMapping("/signup")
    public String registerUser(User user, Model model) { // Added Model to pass the error message
        
        // 1. CHECK FOR DUPLICATE EMAIL
        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            // User already exists.
            model.addAttribute("user", user); // Keep form data (except password)
            model.addAttribute("signupError", "An account already exists with this email address.");
            return "signup"; // Return to the signup page with the error
        }
        
        // 2. PROCEED WITH HASHING AND SAVING
        String hashedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashedPassword); 
        
        userRepo.save(user);
        return "redirect:/login";
    }

    // --- Login Handlers ---
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(User user, Model model, HttpSession session) {
        // Find user by email
        return userRepo.findByEmail(user.getEmail())
            .filter(foundUser -> {
                // HASHING FIX: Use passwordEncoder.matches() to securely verify password
                return passwordEncoder.matches(user.getPassword(), foundUser.getPassword()); 
            })
            .map(foundUser -> {
                // Login Success: Set session attributes
                session.setAttribute("userEmail", foundUser.getEmail());
                session.setAttribute("isLoggedIn", true);
                
                // Basic Admin Check
                if ("admin@lapease.com".equals(foundUser.getEmail())) {
                    session.setAttribute("isAdmin", true);
                } else {
                    session.setAttribute("isAdmin", false);
                }
                
                return "redirect:/browse";
            })
            .orElseGet(() -> { // Login Failure
                model.addAttribute("loginError", "Invalid email or password.");
                return "login";
            });
    }

    // --- Logout Handler ---
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
    
    // --- User Dashboard Handler ---
    @GetMapping("/dashboard")
    public String viewUserDashboard(Model model, HttpSession session) {
        // 1. Require Login (Security Check)
        if (session.getAttribute("isLoggedIn") == null || !(boolean)session.getAttribute("isLoggedIn")) {
            return "redirect:/login"; 
        }
        
        // 2. Get User Email from Session
        String userEmail = (String) session.getAttribute("userEmail");
        
        // 3. Fetch Rental History
        List<?> userRentals = rentalRepo.findByUserEmail(userEmail);
        
        // 4. Pass data to the HTML template
        model.addAttribute("rentals", userRentals);
        model.addAttribute("userEmail", userEmail);
        
        return "dashboard";
    }
}