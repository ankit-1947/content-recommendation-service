package io.github.ankit1947.movie_recommendation_service.service;

import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchResult;
import io.github.ankit1947.movie_recommendation_service.model.RecommendationResult;

import java.util.List;
import java.util.Map;

public interface RecommendationService {
	List<QdrantSearchResult> searchContent(String collectionName, List<Double> embedding);

    Map<String, List<RecommendationResult>> searchByMetrics(String query);
}
