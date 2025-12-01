package com.shorgan.rentals.repository;

import com.shorgan.rentals.entity.Document;
import com.shorgan.rentals.entity.DocumentType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DocumentRepository extends JpaRepository<Document, UUID>, JpaSpecificationExecutor<Document> {

    Page<Document> findByUploadedById(UUID uploadedById, Pageable pageable);

    Page<Document> findByDocumentType(DocumentType documentType, Pageable pageable);

    List<Document> findByRelatedEntityTypeAndRelatedEntityId(String relatedEntityType, UUID relatedEntityId);

    List<Document> findByUploadedByIdAndDocumentType(UUID uploadedById, DocumentType documentType);
}
