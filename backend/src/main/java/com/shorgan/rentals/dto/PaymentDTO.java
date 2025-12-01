package com.shorgan.rentals.dto;

import com.shorgan.rentals.entity.PaymentMethod;
import com.shorgan.rentals.entity.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDTO {
    private UUID id;
    private UUID leaseId;
    private UserDTO payer;
    private BigDecimal amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus status;
    private String transactionId;
    private LocalDateTime paymentDate;
    private LocalDate periodStart;
    private LocalDate periodEnd;
    private String description;
    private LocalDateTime createdAt;
}
