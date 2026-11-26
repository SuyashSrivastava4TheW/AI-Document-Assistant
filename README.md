# AI Document Assistant

A Retrieval-Augmented Generation (RAG) application built using **Java, Spring Boot, Spring AI, Google Gemini, and MySQL**. It allows users to upload PDF documents and ask questions about their content using semantic search and LLM-powered responses.

## Features

- **PDF Text Extraction:** Extracts text from uploaded PDF documents using Apache PDFBox.
- **Text Chunking:** Splits extracted text into smaller overlapping chunks for better context retrieval.
- **Vector Embeddings:** Generates 3072-dimensional embeddings using Google's Gemini embedding model.
- **Persistent Storage:** Stores document metadata, text chunks, and embedding vectors in MySQL.
- **Semantic Search:** Uses cosine similarity to find the most relevant document chunks for a user's question.
- **RAG-based Question Answering:** Supplies retrieved document context to Gemini to generate grounded responses.
- **REST APIs:** Provides endpoints for document uploads and document-based conversations.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 26 | Programming language |
| Spring Boot 4.1.2 | Backend framework |
| Spring AI 2.0.0 | AI model integration |
| Google Gemini | Chat generation and embeddings |
| MySQL 8.0 | Database |
| Spring Data JPA | Database persistence |
| Apache PDFBox | PDF text extraction |
| Maven | Dependency management |
| Postman | API testing |

## Architecture

### Document Upload Flow

1. User uploads a PDF file.
2. Apache PDFBox extracts its text.
3. The text is divided into overlapping chunks.
4. Gemini generates an embedding for each chunk.
5. Embeddings are converted into binary data.
6. Document metadata, chunk content, and embeddings are stored in MySQL.

### Question Answering Flow

1. User submits a question along with a document ID.
2. Gemini generates an embedding for the question.
3. The application retrieves the selected document's chunks from MySQL.
4. Stored embeddings are converted back into float arrays.
5. Java calculates cosine similarity between the question embedding and each chunk embedding.
6. The top 3 most relevant chunks are selected.
7. Retrieved context and the user's question are sent to Gemini.
8. Gemini generates an answer based on the supplied document context.

## API Endpoints

### 1. Upload PDF

`POST /api/documents/upload`

Upload a PDF document using `multipart/form-data`.

| Parameter | Type | Description |
|---|---|---|
| file | File | PDF document to upload |

**Example response:**

```text
Document uploaded successfully. Document ID: 1
```

### 2. Ask a Question

`POST /api/chat`

**Request Body:**

```json
{
  "documentId": 1,
  "message": "Summarize the main points of this document."
}
```

The application retrieves relevant chunks from the specified document and generates a contextual answer.

## Database Design

The application uses two main entities:

- **Document:** Stores document metadata, including its ID, filename, and upload timestamp.
- **DocumentChunk:** Stores individual text chunks, their binary embedding representations, and their associated document ID.

Each document can contain multiple chunks.

## Setup and Configuration

### Prerequisites

- Java 26
- MySQL 8.0+
- Google Gemini API key
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
cd YOUR_REPOSITORY
```

### 2. Create the Database

```sql
CREATE DATABASE ai_document_assistant;
```

### 3. Configure Environment Variables

Set the following environment variables on your system:

```text
GEMINI_API_KEY=your_gemini_api_key
DB_PASSWORD=your_mysql_password
```

### 4. Configure Application Properties

Update `src/main/resources/application.properties`:

```properties
spring.ai.google.genai.api-key=${GEMINI_API_KEY}
spring.ai.google.genai.chat.model=gemini-3.8-flash

spring.ai.google.genai.embedding.api-key=${GEMINI_API_KEY}
spring.ai.google.genai.embedding.text.model=gemini-embedding-001

spring.datasource.url=jdbc:mysql://localhost:3306/ai_document_assistant
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
```

### 5. Run the Application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The application runs at:

`http://localhost:8080`

## Current Limitations

- Semantic similarity calculations are performed in Java rather than by a native MySQL vector index.
- Retrieval currently uses
