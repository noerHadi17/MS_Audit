package com.wms.audit.kafka;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.wms.audit.entity.AuditTrail;
import com.wms.audit.repository.AuditTrailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class AuditEventConsumer {
    private final AuditTrailRepository repository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "audit.events", groupId = "wms-audit-group")
    public void handle(@Payload String payload) {
        try {
            Map<String, Object> evt = objectMapper.readValue(payload, new TypeReference<Map<String, Object>>() {});
            Object eid = evt.get("eventId");
            if (eid == null) return; // drop invalid
            UUID eventId = UUID.fromString(String.valueOf(eid));
            if (repository.existsById(eventId)) return; // idempotent
            AuditTrail at = AuditTrail.builder()
                    .auditId(eventId)
                    .eventTime(parseTime(evt.get("occurredAt")))
                    .serviceName((String) evt.get("serviceName"))
                    .action((String) evt.get("action"))
                    .status((String) evt.get("status"))
                    .email((String) evt.get("email"))
                    .description((String) evt.get("description"))
                    .build();
            Object cid = evt.get("customerId");
            if (cid != null) {
                try { at.setCustomerId(UUID.fromString(String.valueOf(cid))); } catch (Exception ignored) {}
            }
            repository.save(at);
            System.out.println("[audit] saved eventId=" + eventId + " action=" + at.getAction());
        } catch (Exception ignored) {
            System.out.println("[audit] failed to consume: " + ignored.getMessage());
        }
    }

    private OffsetDateTime parseTime(Object val) {
        try { return OffsetDateTime.parse(String.valueOf(val)); } catch (Exception e) { return OffsetDateTime.now(); }
    }
}
