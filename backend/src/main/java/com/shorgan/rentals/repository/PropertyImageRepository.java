package com.shorgan.rentals.repository;

import com.shorgan.rentals.entity.PropertyImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PropertyImageRepository extends JpaRepository<PropertyImage, UUID> {

    List<PropertyImage> findByPropertyIdOrderByDisplayOrderAsc(UUID propertyId);

    Optional<PropertyImage> findByPropertyIdAndIsPrimaryTrue(UUID propertyId);

    void deleteByPropertyId(UUID propertyId);
}
