package com.wms.audit.web;

import com.wms.audit.entity.AuditTrail;
import com.wms.audit.repository.AuditTrailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.Locale;
import java.util.UUID;

@RestController
@RequestMapping("/v1/audit")
@RequiredArgsConstructor
@lombok.extern.slf4j.Slf4j
public class AuditController {
    private final AuditTrailRepository repository;
    private final MessageSource messageSource;

    @GetMapping
    public ResponseEntity<ResponseWrapper<Page<AuditTrail>>> get(
            @RequestParam(required = false) UUID customerId,
            @RequestParam(required = false, defaultValue = "") String action,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime to,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Locale locale) {
        log.info("[audit] fetch customerId={} action={} page={} size={}", customerId, action, page, size);
        Pageable pageable = PageRequest.of(page, size);
        OffsetDateTime fromVal = from != null ? from : OffsetDateTime.now().minusDays(365);
        OffsetDateTime toVal = to != null ? to : OffsetDateTime.now().plusDays(1);
        Page<AuditTrail> result;
        if (customerId != null) {
            result = repository.findAllByCustomerIdAndActionContainingAndEventTimeBetween(customerId, action, fromVal, toVal, pageable);
        } else {
            result = repository.findAll(pageable);
        }
        String msg = messageSource.getMessage("AUDIT_FETCH_SUCCESS", null, locale);
        return ResponseEntity.ok(ApiResponseUtil.success(result, "AUDIT_FETCH_SUCCESS", msg));
    }
}
