package com.shorgan.rentals.repository;

import com.shorgan.rentals.entity.Payment;
import com.shorgan.rentals.entity.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, UUID>, JpaSpecificationExecutor<Payment> {

    Page<Payment> findByPayerId(UUID payerId, Pageable pageable);

    Page<Payment> findByLeaseId(UUID leaseId, Pageable pageable);

    Page<Payment> findByStatus(PaymentStatus status, Pageable pageable);

    Optional<Payment> findByStripePaymentIntentId(String stripePaymentIntentId);

    Optional<Payment> findByTransactionId(String transactionId);

    @Query("SELECT SUM(p.amount) FROM Payment p WHERE p.lease.id = :leaseId AND p.status = 'COMPLETED'")
    BigDecimal getTotalPaidForLease(@Param("leaseId") UUID leaseId);

    @Query("SELECT p FROM Payment p WHERE p.lease.tenant.id = :tenantId AND p.paymentDate BETWEEN :startDate AND :endDate")
    List<Payment> findPaymentsByTenantAndDateRange(
        @Param("tenantId") UUID tenantId,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
}
