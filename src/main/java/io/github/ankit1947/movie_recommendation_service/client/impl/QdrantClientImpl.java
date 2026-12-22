package io.github.ankit1947.movie_recommendation_service.client.impl;


import io.github.ankit1947.movie_recommendation_service.client.QdrantClient;
import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchRequest;
import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchResponse;
import io.github.ankit1947.movie_recommendation_service.model.QdrantUpsertRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class QdrantClientImpl implements QdrantClient {

    private final RestClient restClient;

    public QdrantClientImpl() {
        this.restClient = RestClient.builder().baseUrl("http://localhost:6333").build();
    }

    @Override
    public void upsert(String collectionName, QdrantUpsertRequest request) {
        restClient.put().uri("/collections/" + collectionName + "/points?wait=true").body(request).retrieve().toBodilessEntity();
    }

    @Override
    public QdrantSearchResponse search(String collectionName, QdrantSearchRequest request) {
        return restClient.post()
                .uri("/collections/" + collectionName + "/points/query")
                .body(request)
                .retrieve()
                .body(QdrantSearchResponse.class);
    }
}
