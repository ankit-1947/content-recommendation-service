package io.github.ankit1947.movie_recommendation_service.service.impl;

import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.repository.ContentRepository;
import io.github.ankit1947.movie_recommendation_service.service.ContentManagementService;
import io.github.ankit1947.movie_recommendation_service.service.EmbeddingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;


@Service
public class ContentManagementServiceImpl implements ContentManagementService {

    @Autowired
    private EmbeddingService embeddingService;

    @Autowired
    ContentRepository contentRepository;

    @Override
    public Content addContent(Content content) {
        String embeddingText = buildEmbeddingText(content);
        List<Double> embeddings = embeddingService.getEmbeddings(embeddingText);
        contentRepository.save(content, embeddings);
        return content;
    }


    @Override
    public void loadFile() {
        try {
            ObjectMapper objectMapper = new ObjectMapper();

            File file = new File("/Users/ankitkhatri/Desktop/Reco-System/indian_content.json");

            List<Content> contents = objectMapper.readValue(
                    file,
                    new TypeReference<List<Content>>() {}
            );

            System.out.println("Total records loaded: " + contents.size());

            int batchSize = 50;
            int totalSaved = 0;

            for (int i = 0; i < contents.size(); i += batchSize) {

                int end = Math.min(i + batchSize, contents.size());

                List<Content> batch = contents.subList(i, end);

                // Step 1: Build embedding text for every content
                List<String> embeddingTexts = batch.stream()
                        .map(this::buildEmbeddingText)
                        .toList();



                // Step 2: Generate embeddings in batch using Ollama
                List<List<Double>> embeddings = embeddingService.getEmbeddings(embeddingTexts);

                for ( List<Double> embedding : embeddings) {
                    Double val = Math.sqrt(
                            embedding.stream()
                                    .mapToDouble(value -> value * value)
                                    .sum()
                    );
                    System.out.println("Embedding size: " + val);
                }

                if (embeddings.size() != batch.size()) {
                    throw new IllegalStateException("Embedding count does not match content count");
                }

                for (int j = 0; j < batch.size(); j++) {
                    contentRepository.save(batch.get(j), embeddings.get(j));
                    totalSaved++;
                }

            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to load content JSON file", e);
        }
    }


    @Override
    public List<Content> getAllContent() {
        return List.of();
    }

    @Override
    public Content getContentById(Long id) {
        return null;
    }

    @Override
    public Content updateContent(Long id, Content content) {
        return null;
    }

    @Override
    public void deleteContent(Long id) {

    }

    private String buildEmbeddingText(Content content)
    {
        StringBuilder sb = new StringBuilder();
        sb.append("Title: ").append(content.getTitle()).append("\n");
        sb.append("Description: ").append(content.getDescription()).append("\n");
        sb.append("Actors: ").append(String.join(", ", content.getActors())).append("\n");
        sb.append("Content Type: ").append(content.getContentType()).append("\n");
        sb.append("Genres: ").append(String.join(", ", content.getGenres())).append("\n");
        sb.append("Language: ").append(content.getLang()).append("\n");

        return sb.toString();
    }
}
