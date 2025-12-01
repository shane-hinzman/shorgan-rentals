package com.shorgan.rentals.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class CreatePropertyRequest {
    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Address is required")
    private String addressLine1;

    private String addressLine2;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "State is required")
    private String state;

    @NotBlank(message = "ZIP code is required")
    private String zipCode;

    private String country = "USA";

    @NotBlank(message = "Property type is required")
    private String propertyType;

    @NotNull(message = "Number of bedrooms is required")
    @Min(value = 0, message = "Bedrooms must be at least 0")
    private Integer bedrooms;

    @NotNull(message = "Number of bathrooms is required")
    @DecimalMin(value = "0.0", message = "Bathrooms must be at least 0")
    private BigDecimal bathrooms;

    private Integer squareFeet;

    @NotNull(message = "Rent amount is required")
    @DecimalMin(value = "0.0", message = "Rent amount must be positive")
    private BigDecimal rentAmount;

    @NotNull(message = "Security deposit is required")
    @DecimalMin(value = "0.0", message = "Security deposit must be positive")
    private BigDecimal securityDeposit;

    @NotNull(message = "Available from date is required")
    @FutureOrPresent(message = "Available date must be in the present or future")
    private LocalDate availableFrom;

    private Boolean petFriendly = false;
    private Boolean parkingAvailable = false;
    private List<String> amenities;
}
