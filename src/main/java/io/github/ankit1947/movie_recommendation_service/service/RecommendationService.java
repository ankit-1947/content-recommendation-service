package io.github.ankit1947.movie_recommendation_service.service;

import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.model.recommendation.ContentGenreRequest;
import io.github.ankit1947.movie_recommendation_service.model.recommendation.ContentPreferenceRequest;
import io.github.ankit1947.movie_recommendation_service.model.recommendation.ContentSearchRequest;

import java.util.List;

public interface RecommendationService {
	List<Content> findSimilarContent(Long movieId);

	List<Content> searchContent(ContentSearchRequest request);

	List<Content> recommendByPreferences(ContentPreferenceRequest request);

	List<Content> recommendByGenres(ContentGenreRequest request);
}
