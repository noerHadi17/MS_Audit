package com.wms.audit.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = EntityNames.AUDIT_TRAIL)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditTrail {
    @Id
    @Column(name = EntityNames.AuditTrail.AUDIT_ID)
    private UUID auditId;

    @Column(name = EntityNames.AuditTrail.EVENT_TIME)
    private OffsetDateTime eventTime;

    @Column(name = EntityNames.AuditTrail.SERVICE_NAME)
    private String serviceName;

    @Column(name = EntityNames.AuditTrail.ACTION)
    private String action;

    @Column(name = EntityNames.AuditTrail.CUSTOMER_ID)
    private UUID customerId;

    @Column(name = EntityNames.AuditTrail.EMAIL)
    private String email;

    @Column(name = EntityNames.AuditTrail.STATUS)
    private String status;

    @Column(name = EntityNames.AuditTrail.DESCRIPTION)
    private String description;
}
