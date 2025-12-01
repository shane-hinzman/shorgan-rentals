package com.shorgan.rentals.repository;

import com.shorgan.rentals.entity.ApplicationResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ApplicationResponseRepository extends JpaRepository<ApplicationResponse, UUID> {

    List<ApplicationResponse> findByApplicationId(UUID applicationId);

    void deleteByApplicationId(UUID applicationId);
}
