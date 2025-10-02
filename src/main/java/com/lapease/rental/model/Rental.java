package com.lapease.rental.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Rental {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // User Info (from booking.html form)
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private String customerAddress;
    
    // KYC FIELDS
    private String nationalIdType; 
    private String nationalIdNumber; 
    
    // VERIFICATION FIELDS
    private boolean termsAgreed;
    private boolean identityVerified;
    
    // Rental Details 
    private Long laptopId; 
    private String laptopName; 
    private LocalDate startDate; 
    private LocalDate endDate;   
    private int totalCost;       
    
    // Risk Mitigation Field
    private int securityDepositAmount; 

    // History and Management Fields
    private String userEmail; 
    private String status; // Rental Status: "Active", "Returned"
    private String deliveryStatus; // e.g., "Pending", "Out for Delivery", "Delivered"

    // NEW FIELD: To log why an order was canceled by Admin/Driver
    private String cancellationReason; 

    public Rental() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    
    public String getCustomerPhone() { return customerPhone; }
    public void setCustomerPhone(String customerPhone) { this.customerPhone = customerPhone; }
    
    public String getCustomerAddress() { return customerAddress; }
    public void setCustomerAddress(String customerAddress) { this.customerAddress = customerAddress; }
    
    // KYC Getters and Setters
    public String getNationalIdType() { return nationalIdType; }
    public void setNationalIdType(String nationalIdType) { this.nationalIdType = nationalIdType; }
    
    public String getNationalIdNumber() { return nationalIdNumber; }
    public void setNationalIdNumber(String nationalIdNumber) { this.nationalIdNumber = nationalIdNumber; }
    
    // Verification Getters and Setters
    public boolean isTermsAgreed() { return termsAgreed; }
    public void setTermsAgreed(boolean termsAgreed) { this.termsAgreed = termsAgreed; }
    
    public boolean isIdentityVerified() { return identityVerified; }
    public void setIdentityVerified(boolean identityVerified) { this.identityVerified = identityVerified; }
    
    // Security Deposit Getter and Setter
    public int getSecurityDepositAmount() { return securityDepositAmount; }
    public void setSecurityDepositAmount(int securityDepositAmount) { this.securityDepositAmount = securityDepositAmount; }

    // Rental Detail Getters/Setters
    public Long getLaptopId() { return laptopId; }
    public void setLaptopId(Long laptopId) { this.laptopId = laptopId; }
    
    public String getLaptopName() { return laptopName; }
    public void setLaptopName(String laptopName) { this.laptopName = laptopName; }
    
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    
    public int getTotalCost() { return totalCost; }
    public void setTotalCost(int totalCost) { this.totalCost = totalCost; }
    
    // History Getters/Setters
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getDeliveryStatus() { return deliveryStatus; }
    public void setDeliveryStatus(String deliveryStatus) { this.deliveryStatus = deliveryStatus; }
    
    // NEW GETTER AND SETTER for Cancellation Reason
    public String getCancellationReason() { return cancellationReason; }
    public void setCancellationReason(String cancellationReason) { this.cancellationReason = cancellationReason; }
}