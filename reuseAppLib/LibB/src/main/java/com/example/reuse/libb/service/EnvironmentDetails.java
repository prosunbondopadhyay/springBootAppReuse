package com.example.reuse.libb.service;

import java.time.LocalDateTime;

public record EnvironmentDetails(
        String applicationName,
        String activeProfiles,
        String zoneId,
        LocalDateTime timestamp,
        boolean cloudFoundryDetected
) {
}
