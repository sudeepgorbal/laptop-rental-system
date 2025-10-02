package com.lapease.rental;

import com.lapease.rental.model.Laptop;
import com.lapease.rental.repository.LaptopRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LaptopDataInitializer {

    @Bean
    public CommandLineRunner initDatabase(LaptopRepository repository) {
        return args -> {
            // Data pulled directly from browse.html, with NEW 'quantityInStock' added at the end.
            
            // To test the "Out of Stock" feature immediately, one laptop is set to 0.
            
            repository.save(new Laptop("HP 15s-fq5111TU", "Intel i5 12th Gen • 8GB RAM • 512GB SSD • Windows 11", "Budget Laptops", 500, "hp15s.jpg", 5));
            repository.save(new Laptop("Lenovo IdeaPad Slim 3", "Intel i5 • 8GB RAM • 512GB SSD • Windows 11", "Budget Laptops", 450, "ideapad_slim3.jpg", 3));
            repository.save(new Laptop("Dell Vostro 3530", "Intel i5 • 8GB RAM • 512GB SSD • Windows 11", "Mid-Range Laptops", 800, "vastro3530.jpg", 5));
            // Setting MacBook Air M2 to 0 to demonstrate "Out of Stock" feature
            repository.save(new Laptop("Apple MacBook Air M2", "Apple M2 • 16GB RAM • 1TB SSD • macOS", "High-Performance", 1600, "macm2.jpg", 0)); 
            repository.save(new Laptop("Dell XPS 13", "Intel Ultra 7 • 32GB RAM • 1TB SSD • Windows 11", "High-Performance", 1500, "xps_13.jpg", 2));
        };
    }
}