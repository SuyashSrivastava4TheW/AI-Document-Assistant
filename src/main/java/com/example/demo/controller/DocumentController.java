package com.example.demo.controller;


import com.example.demo.entity.Document;
import com.example.demo.service.DocumentStorageService;
import com.example.demo.service.EmbeddingService;
import com.example.demo.service.PdfService;
import com.example.demo.service.TextChunker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {
    private final PdfService pdfService;
    private final TextChunker textChunker;
    private final EmbeddingService embeddingService;
    @Autowired
    private DocumentStorageService documentStorageService;

    public DocumentController(PdfService pdfService,TextChunker textChunker,EmbeddingService embeddingService) {
        this.pdfService = pdfService;
        this.textChunker = textChunker;
        this.embeddingService = embeddingService;
    }
    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) throws IOException {
        String extractfile = pdfService.extractText(file);
        List<String> chunks = textChunker.chunkText(extractfile);
        List<float[]> embeddings = embeddingService.generateEmbeddings(chunks);
        Long id = documentStorageService.saveDocument(file.getOriginalFilename(),chunks,embeddings);
        return ResponseEntity.ok("Document uploaded successfully. Document ID: " + id);
    }

    @GetMapping("/test-embedding")
    public ResponseEntity<String> testEmbedding() throws IOException {
        List<String> chunks = List.of("Java is a programming language.",
                "Spring Boot is used to build backend applications.");
        List<float[]> embeddings = embeddingService.generateEmbeddings(chunks);
        return ResponseEntity.ok("Number of embeddings: " + embeddings.size()
                + "\nDimensions of first embedding: " + embeddings.get(0).length);
    }
}
