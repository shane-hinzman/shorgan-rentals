package com.shorgan.rentals.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PropertyImageDTO {
    private UUID id;
    private String fileName;
    private String fileUrl;
    private Boolean isPrimary;
    private Integer displayOrder;
}
