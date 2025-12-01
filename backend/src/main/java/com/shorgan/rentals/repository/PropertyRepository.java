package com.shorgan.rentals.repository;

import com.shorgan.rentals.entity.Property;
import com.shorgan.rentals.entity.PropertyStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface PropertyRepository extends JpaRepository<Property, UUID>, JpaSpecificationExecutor<Property> {

    Page<Property> findByStatus(PropertyStatus status, Pageable pageable);

    Page<Property> findByCity(String city, Pageable pageable);

    Page<Property> findByState(String state, Pageable pageable);

    @Query("SELECT p FROM Property p WHERE p.status = :status AND p.rentAmount BETWEEN :minRent AND :maxRent")
    Page<Property> findByStatusAndRentAmountBetween(
        @Param("status") PropertyStatus status,
        @Param("minRent") BigDecimal minRent,
        @Param("maxRent") BigDecimal maxRent,
        Pageable pageable
    );

    @Query("SELECT p FROM Property p WHERE p.status = 'AVAILABLE' AND p.availableFrom <= :date")
    List<Property> findAvailableProperties(@Param("date") LocalDate date);

    List<Property> findByCreatedById(UUID createdById);
}
