package com.infuse.credito.config.logging.messaging.dto;

public record AppLogEvent(
        java.time.Instant timestamp,
        String ip,
        String method,
        String path,
        String level
) {}
