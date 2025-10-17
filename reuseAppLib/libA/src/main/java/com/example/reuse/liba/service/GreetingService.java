package com.example.reuse.liba.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

/**
 * Provides a friendly greeting message that can be reused by other Spring components.
 */
@Service
public class GreetingService {

    private final String productName;

    public GreetingService(@Value("${liba.product-name:Spring Reuse Suite}") String productName) {
        this.productName = productName;
    }

    public String buildGreeting(String recipient) {
        String safeRecipient = (recipient == null || recipient.isBlank()) ? "friend" : recipient.trim();
        return "Hello %s! Welcome to %s on %s."
                .formatted(safeRecipient, productName, LocalDate.now());
    }
}
