package io.github.ankit1947.movie_recommendation_service.service.impl;

import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.model.QdrantPoint;
import io.github.ankit1947.movie_recommendation_service.repository.ContentRepository;
import io.github.ankit1947.movie_recommendation_service.service.ContentManagementService;
import io.github.ankit1947.movie_recommendation_service.service.EmbeddingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
