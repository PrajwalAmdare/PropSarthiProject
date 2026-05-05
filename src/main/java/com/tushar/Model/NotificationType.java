package com.tushar.Model;


public enum NotificationType {

    // ------- Area Admin -------
    PROPERTY_UPLOADED,
    PROPERTY_SOLD,
    INQUIRY_RECEIVED,
    LEAD_STATUS_CHANGED,
    TODAY_SITE_VISIT,
    TODAY_CALL_VISIT,

    // ------- Channel Partner / Agent -------
    TASK_ASSIGNED_BY_AREA_ADMIN,
    STATUS_CHANGED_BY_ADMIN_OR_AGENT,
    AGENT_CALL_VISIT,
    AGENT_SITE_VISIT
}

