package com.example.reuse.libb.service;

import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;

import static org.assertj.core.api.Assertions.assertThat;

class EnvironmentInfoServiceTest {

    @Test
    void shouldReportApplicationMetadata() {
        MockEnvironment environment = new MockEnvironment();
        environment.setProperty("spring.application.name", "TestApp");
        environment.setActiveProfiles("cf");

        EnvironmentInfoService service = new EnvironmentInfoService(environment);

        EnvironmentDetails details = service.currentDetails();

        assertThat(details.applicationName()).isEqualTo("TestApp");
        assertThat(details.activeProfiles()).contains("cf");
    }
}
