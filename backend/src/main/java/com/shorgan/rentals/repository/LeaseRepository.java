package com.shorgan.rentals.repository;

import com.shorgan.rentals.entity.Lease;
import com.shorgan.rentals.entity.LeaseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LeaseRepository extends JpaRepository<Lease, UUID>, JpaSpecificationExecutor<Lease> {

    Page<Lease> findByTenantId(UUID tenantId, Pageable pageable);

    Page<Lease> findByPropertyId(UUID propertyId, Pageable pageable);

    Page<Lease> findByStatus(LeaseStatus status, Pageable pageable);

    Optional<Lease> findByPropertyIdAndStatus(UUID propertyId, LeaseStatus status);

    @Query("SELECT l FROM Lease l WHERE l.status = 'ACTIVE' AND l.leaseEndDate BETWEEN :startDate AND :endDate")
    List<Lease> findExpiringLeases(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    List<Lease> findByTenantIdAndStatus(UUID tenantId, LeaseStatus status);
}
