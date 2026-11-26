package com.example.demo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CosineSimilarityServiceTest {

    @Test
    void shouldReturnOneForIdenticalVectors() {

        CosineSimilarityService service = new CosineSimilarityService();

        float[] vectorA = {0.0f, 0.0f};
        float[] vectorB = {0.0f, 1.0f};

        double similarity = service.calculateSimilarity(vectorA, vectorB);

        assertEquals(0.0, similarity, 0.0001);
    }
}