package com.example.demo.service;

import com.example.demo.entity.DocumentChunk;
import com.example.demo.repository.DocumentChunkRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentRetrievalService {

    private final DocumentChunkRepository documentChunkRepository;
    private final EmbeddingConverter embeddingConverter;
    private final CosineSimilarityService cosineSimilarityService;

    public DocumentRetrievalService(
            DocumentChunkRepository documentChunkRepository,
            EmbeddingConverter embeddingConverter,
            CosineSimilarityService cosineSimilarityService) {

        this.documentChunkRepository = documentChunkRepository;
        this.embeddingConverter = embeddingConverter;
        this.cosineSimilarityService = cosineSimilarityService;
    }
    public List<DocumentChunk> retrieveRelevantChunks(
            Long  documentId,
            float[] questionEmbedding,
            int topK) {

        List<DocumentChunk> allChunks = documentChunkRepository.findByDocument_Id(documentId);

        return allChunks.stream()
                .map(chunk -> {
                    float[] chunkembedding = embeddingConverter.toFloats(chunk.getEmbedding());
                    double score = cosineSimilarityService.calculateSimilarity(chunkembedding, questionEmbedding);
                    return new ScoredChunk(chunk, score);
                })
                .sorted((a,b) -> Double.compare(b.score(),a.score()))
                .limit(topK)
                .map(ScoredChunk::chunk)
                .toList();
    }
    private record ScoredChunk(DocumentChunk chunk, double score) {}
}