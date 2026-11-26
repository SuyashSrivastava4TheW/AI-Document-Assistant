
package com.example.demo.service;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmbeddingService {

    private final EmbeddingModel embeddingModel;

    public EmbeddingService(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    public List<float[]> generateEmbeddings(List<String> chunks) {

        return chunks.stream()
                .map(embeddingModel::embed) //.map(chunk -> embeddingModel.embed(chunk))
                .toList();
    }
}
