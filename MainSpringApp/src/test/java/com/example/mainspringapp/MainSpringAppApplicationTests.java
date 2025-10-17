package com.example.mainspringapp;

import com.example.mainspringapp.web.InfoResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class MainSpringAppApplicationTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void shouldExposeInfoEndpointUsingReusableLibraries() {
        ResponseEntity<InfoResponse> response = restTemplate
                .getForEntity("/api/info?name=Sam", InfoResponse.class);

        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().greeting()).contains("Sam");
    }
}
