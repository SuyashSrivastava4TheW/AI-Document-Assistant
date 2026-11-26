
package com.example.demo.service;

import com.example.demo.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Document;
import com.example.demo.entity.DocumentChunk;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DocumentStorageService {

    private final DocumentRepository documentRepository;
    private final EmbeddingConverter embeddingConverter;

    public DocumentStorageService(
            DocumentRepository documentRepository,
            EmbeddingConverter embeddingConverter) {

        this.documentRepository = documentRepository;
        this.embeddingConverter = embeddingConverter;
    }


    public Long saveDocument(
            String fileName,
            List<String> chunks,
            List<float[]> embeddings) {

        if (chunks.size() != embeddings.size()) {
            throw new IllegalArgumentException(
                    "Number of chunks and embeddings must match"
            );
        }

        Document document = new Document();

        document.setFileName(fileName);
        document.setUploadedAt(LocalDateTime.now());

        for (int i = 0; i < chunks.size(); i++) {

            DocumentChunk documentChunk = new DocumentChunk();

            documentChunk.setContent(chunks.get(i));

            documentChunk.setEmbedding(
                    embeddingConverter.toBytes(embeddings.get(i))
            );

            document.addChunk(documentChunk);
        }

        Document savedDocument = documentRepository.save(document);

        return savedDocument.getId();
    }

}
