package io.github.ankit1947.movie_recommendation_service.service;

import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchResult;

import java.util.List;

public interface RecommendationService {
	List<QdrantSearchResult> searchContent(String query);
}
