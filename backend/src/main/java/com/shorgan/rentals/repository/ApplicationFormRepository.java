package com.shorgan.rentals.repository;

import com.shorgan.rentals.entity.ApplicationForm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ApplicationFormRepository extends JpaRepository<ApplicationForm, UUID> {

    List<ApplicationForm> findByIsActiveTrue();

    Optional<ApplicationForm> findByIsDefaultTrue();

    List<ApplicationForm> findByCreatedById(UUID createdById);
}
