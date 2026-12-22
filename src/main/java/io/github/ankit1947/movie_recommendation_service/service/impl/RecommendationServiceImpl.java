package io.github.ankit1947.movie_recommendation_service.service.impl;

import io.github.ankit1947.movie_recommendation_service.client.QdrantClient;
import io.github.ankit1947.movie_recommendation_service.model.*;
import io.github.ankit1947.movie_recommendation_service.service.EmbeddingService;
import io.github.ankit1947.movie_recommendation_service.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("recommendations")
public class RecommendationServiceImpl implements RecommendationService {

    @Autowired
    QdrantClient qdrantClient;

    @Autowired
    EmbeddingService embeddingService;

    @Override
    public List<QdrantSearchResult> searchContent(String collectionName,List<Double> embedding) {
        QdrantSearchRequest searchRequest = new QdrantSearchRequest();
        searchRequest.setQuery(embedding);
        searchRequest.setWithPayload(true);
        searchRequest.setLimit(10);
        searchRequest.setWithVector(false);
        QdrantSearchResponse response = qdrantClient.search(collectionName, searchRequest);

        return response==null || response.getResult() == null ||
                response.getResult().getPoints() == null ? null : response.getResult().getPoints();
    }


    @Override
    public Map<String, List<RecommendationResult>> searchByMetrics(String query) {

        List<Double> embedding = embeddingService.getEmbeddings(query);

        List<QdrantSearchResult> resultsCosine = this.searchContent("contents_cosine",embedding);
        List<QdrantSearchResult> resultsDot = this.searchContent("contents_dot",embedding);
        List<QdrantSearchResult> resultsEuclidean = this.searchContent("contents_euclidean",embedding);

        return Map.of(
                "COSINE", resultsCosine.stream()
                        .map(this::toRecommendationResult)
                        .toList(),

                "DOT_PRODUCT", resultsDot.stream()
                        .map(this::toRecommendationResult)
                        .toList(),

                "EUCLIDEAN", resultsEuclidean.stream()
                        .map(this::toRecommendationResult)
                        .toList()
        );


    }
    private RecommendationResult toRecommendationResult(
            QdrantSearchResult result) {

        RecommendationResult recommendation = new RecommendationResult();

        recommendation.setId(result.getId());
        recommendation.setScore(result.getScore());
        recommendation.setContent(result.getPayload());

        return recommendation;
    }

}
