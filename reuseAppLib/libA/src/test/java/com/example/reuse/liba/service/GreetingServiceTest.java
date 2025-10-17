package com.example.reuse.liba.service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GreetingServiceTest {

    private final GreetingService greetingService = new GreetingService("Test Product");

    @Test
    void shouldBuildGreetingWithRecipient() {
        String message = greetingService.buildGreeting("Alex");

        assertThat(message).contains("Alex").contains("Test Product");
    }

    @Test
    void shouldFallbackToDefaultRecipient() {
        String message = greetingService.buildGreeting(" ");

        assertThat(message).contains("friend");
    }
}
