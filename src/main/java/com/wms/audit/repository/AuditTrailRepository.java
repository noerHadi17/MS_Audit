package com.wms.audit.repository;

import com.wms.audit.entity.AuditTrail;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.UUID;

public interface AuditTrailRepository extends JpaRepository<AuditTrail, UUID> {
    Page<AuditTrail> findAllByCustomerIdAndActionContainingAndEventTimeBetween(UUID customerId, String action, OffsetDateTime from, OffsetDateTime to, Pageable pageable);
}

