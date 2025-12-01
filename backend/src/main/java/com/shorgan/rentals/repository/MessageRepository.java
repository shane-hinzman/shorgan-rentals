package com.shorgan.rentals.repository;

import com.shorgan.rentals.entity.Message;
import com.shorgan.rentals.entity.MessageStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MessageRepository extends JpaRepository<Message, UUID>, JpaSpecificationExecutor<Message> {

    Page<Message> findByRecipientIdOrderByCreatedAtDesc(UUID recipientId, Pageable pageable);

    Page<Message> findBySenderIdOrderByCreatedAtDesc(UUID senderId, Pageable pageable);

    @Query("SELECT m FROM Message m WHERE (m.sender.id = :userId OR m.recipient.id = :userId) ORDER BY m.createdAt DESC")
    Page<Message> findConversations(@Param("userId") UUID userId, Pageable pageable);

    @Query("SELECT m FROM Message m WHERE ((m.sender.id = :user1Id AND m.recipient.id = :user2Id) OR (m.sender.id = :user2Id AND m.recipient.id = :user1Id)) ORDER BY m.createdAt ASC")
    List<Message> findConversationBetweenUsers(@Param("user1Id") UUID user1Id, @Param("user2Id") UUID user2Id);

    Long countByRecipientIdAndStatus(UUID recipientId, MessageStatus status);

    List<Message> findByParentMessageId(UUID parentMessageId);
}
