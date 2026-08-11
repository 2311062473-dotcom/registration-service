package com.example.registrationservice.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CourseClient {

    private final RestClient restClient;

    public CourseClient(@Value("${course-service.base-url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public void reserveSeat(Long courseId) {
        restClient.patch()
                .uri("/internal/courses/{id}/reserve-seat", courseId)
                .retrieve()
                .toBodilessEntity();
    }

    public void releaseSeat(Long courseId) {
        restClient.patch()
                .uri("/internal/courses/{id}/release-seat", courseId)
                .retrieve()
                .toBodilessEntity();
    }
}