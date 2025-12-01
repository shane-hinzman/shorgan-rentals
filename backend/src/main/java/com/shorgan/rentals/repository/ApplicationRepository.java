package com.shorgan.rentals.repository;

import com.shorgan.rentals.entity.Application;
import com.shorgan.rentals.entity.ApplicationStatus;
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
public interface ApplicationRepository extends JpaRepository<Application, UUID>, JpaSpecificationExecutor<Application> {

    Page<Application> findByApplicantId(UUID applicantId, Pageable pageable);

    Page<Application> findByPropertyId(UUID propertyId, Pageable pageable);

    Page<Application> findByStatus(ApplicationStatus status, Pageable pageable);

    List<Application> findByApplicantIdAndPropertyId(UUID applicantId, UUID propertyId);

    @Query("SELECT COUNT(a) FROM Application a WHERE a.status = :status")
    Long countByStatus(@Param("status") ApplicationStatus status);

    boolean existsByApplicantIdAndPropertyIdAndStatusIn(
        UUID applicantId,
        UUID propertyId,
        List<ApplicationStatus> statuses
    );
}
