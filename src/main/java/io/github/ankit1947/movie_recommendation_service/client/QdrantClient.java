package io.github.ankit1947.movie_recommendation_service.client;

import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchRequest;
import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchResponse;
import io.github.ankit1947.movie_recommendation_service.model.QdrantUpsertRequest;

public interface QdrantClient {
    void upsert(QdrantUpsertRequest request);
    QdrantSearchResponse search(QdrantSearchRequest request);
}
