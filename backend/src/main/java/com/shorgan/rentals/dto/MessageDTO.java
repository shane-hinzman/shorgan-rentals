package com.shorgan.rentals.dto;

import com.shorgan.rentals.entity.MessageStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageDTO {
    private UUID id;
    private UserDTO sender;
    private UserDTO recipient;
    private String subject;
    private String body;
    private MessageStatus status;
    private LocalDateTime readAt;
    private UUID parentMessageId;
    private String relatedEntityType;
    private UUID relatedEntityId;
    private LocalDateTime createdAt;
}
