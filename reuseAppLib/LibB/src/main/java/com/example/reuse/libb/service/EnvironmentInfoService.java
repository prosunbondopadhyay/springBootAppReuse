package com.example.reuse.libb.service;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Map;

/**
 * Supplies lightweight environment metadata that is handy when running on SAP BTP Cloud Foundry.
 */
@Service
public class EnvironmentInfoService {

    private final Environment environment;

    public EnvironmentInfoService(Environment environment) {
        this.environment = environment;
    }

    public EnvironmentDetails currentDetails() {
        String[] activeProfiles = environment.getActiveProfiles();
        String profileSummary = activeProfiles.length == 0 ? "default" : String.join(", ", activeProfiles);

        Map<String, String> envVars = System.getenv();
        boolean cloudFoundryDetected = envVars.containsKey("VCAP_APPLICATION");

        String applicationName = environment.getProperty("spring.application.name",
                envVars.getOrDefault("VCAP_APPLICATION", "main-spring-app"));

        return new EnvironmentDetails(
                cleanAppName(applicationName),
                profileSummary,
                ZoneId.systemDefault().toString(),
                LocalDateTime.now(),
                cloudFoundryDetected
        );
    }

    private String cleanAppName(String raw) {
        if (raw == null || raw.isBlank()) {
            return "main-spring-app";
        }
        if (raw.startsWith("{")) {
            // Fall back to first profile entry if VCAP JSON was injected as a string.
            return Arrays.stream(environment.getActiveProfiles()).findFirst().orElse("main-spring-app");
        }
        return raw.trim();
    }
}
