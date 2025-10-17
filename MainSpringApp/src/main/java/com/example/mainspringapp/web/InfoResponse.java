package com.example.mainspringapp.web;

import com.example.reuse.libb.service.EnvironmentDetails;

public record InfoResponse(
        String greeting,
        EnvironmentDetails environment
) {
}
