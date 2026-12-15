package io.github.ankit1947.movie_recommendation_service.service.impl;

import io.github.ankit1947.movie_recommendation_service.client.QdrantClient;
import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchRequest;
import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchResponse;
import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchResult;
import io.github.ankit1947.movie_recommendation_service.service.EmbeddingService;
import io.github.ankit1947.movie_recommendation_service.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("recommendations")
public class RecommendationServiceImpl implements RecommendationService {

    @Autowired
    QdrantClient qdrantClient;

    @Autowired
    EmbeddingService embeddingService;

    @Override
    public List<QdrantSearchResult> searchContent(String query) {
        List<Double> embedding = embeddingService.getEmbeddings(query);
        QdrantSearchRequest searchRequest = new QdrantSearchRequest();
        searchRequest.setQuery(embedding);
        searchRequest.setWithPayload(true);
        searchRequest.setLimit(10);
        searchRequest.setWithVector(false);
        QdrantSearchResponse response = qdrantClient.search(searchRequest);

        return response==null || response.getResult() == null ||
                response.getResult().getPoints() == null ? null : response.getResult().getPoints();
    }
}
