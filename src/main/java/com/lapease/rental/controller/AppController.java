package com.lapease.rental.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {

    @GetMapping("/")
    public String viewHomePage() {
        return "index"; // Maps to index.html
    }
    
    @GetMapping("/pricing")
    public String viewPricingPage() {
        return "pricing"; // Maps to pricing.html
    }

    @GetMapping("/contact")
    public String viewContactPage() {
        return "contact"; // Maps to contact.html
    }
}