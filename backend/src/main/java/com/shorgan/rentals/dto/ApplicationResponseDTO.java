package com.shorgan.rentals.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationResponseDTO {
    private UUID id;
    private UUID questionId;
    private String questionText;
    private String questionType;
    private String responseText;
    private Boolean responseBoolean;
    private BigDecimal responseNumber;
    private LocalDate responseDate;
    private List<String> responseArray;
}
