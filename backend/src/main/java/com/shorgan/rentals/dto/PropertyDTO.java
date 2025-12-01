package com.shorgan.rentals.dto;

import com.shorgan.rentals.entity.PropertyStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PropertyDTO {
    private UUID id;
    private String title;
    private String description;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private String propertyType;
    private Integer bedrooms;
    private BigDecimal bathrooms;
    private Integer squareFeet;
    private BigDecimal rentAmount;
    private BigDecimal securityDeposit;
    private LocalDate availableFrom;
    private PropertyStatus status;
    private Boolean petFriendly;
    private Boolean parkingAvailable;
    private List<String> amenities;
    private List<PropertyImageDTO> images;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
