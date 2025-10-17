package com.wms.audit.entity;

public final class EntityNames {
    private EntityNames() {}

    public static final String AUDIT_TRAIL = "audit_trail";

    public static final class AuditTrail {
        private AuditTrail() {}
        public static final String AUDIT_ID = "audit_id";
        public static final String EVENT_TIME = "event_time";
        public static final String SERVICE_NAME = "service_name";
        public static final String ACTION = "action";
        public static final String CUSTOMER_ID = "customer_id";
        public static final String EMAIL = "email";
        public static final String STATUS = "status";
        public static final String DESCRIPTION = "description";
    }
}

