package com.shorgan.rentals.dto;

import com.shorgan.rentals.entity.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationDTO {
    private UUID id;
    private PropertyDTO property;
    private UserDTO applicant;
    private ApplicationStatus status;
    private LocalDateTime submittedAt;
    private LocalDateTime reviewedAt;
    private UserDTO reviewedBy;
    private String adminNotes;
    private List<ApplicationResponseDTO> responses;
    private LocalDateTime createdAt;
}
