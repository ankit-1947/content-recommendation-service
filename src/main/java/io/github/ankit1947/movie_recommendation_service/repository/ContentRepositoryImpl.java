package io.github.ankit1947.movie_recommendation_service.repository;

import io.github.ankit1947.movie_recommendation_service.client.QdrantClient;
import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.model.QdrantPoint;
import io.github.ankit1947.movie_recommendation_service.model.QdrantUpsertRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ContentRepositoryImpl implements ContentRepository {

    @Autowired
    QdrantClient qdrantClient;

    @Override
    public Content save(Content content,List<Double> embedding) {
        QdrantPoint point = new QdrantPoint();
        point.setId(content.getId());
        point.setVector(embedding);
        point.setPayload(content);

        QdrantUpsertRequest upsertRequest = new QdrantUpsertRequest();
        upsertRequest.setPoints(List.of(point));

        qdrantClient.upsert("contents_cosine", upsertRequest);
        qdrantClient.upsert("contents_dot", upsertRequest);
        qdrantClient.upsert("contents_euclidean", upsertRequest);

        return content;
    }

    @Override
    public List<Content> findAll() {
        return List.of();
    }

    @Override
    public Optional<Content> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public void deleteById(Long id) {

    }
    // Implementation of ContentRepository methods
}
