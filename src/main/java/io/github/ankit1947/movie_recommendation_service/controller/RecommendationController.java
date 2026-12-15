package io.github.ankit1947.movie_recommendation_service.controller;

import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchResult;
import io.github.ankit1947.movie_recommendation_service.model.recommendation.ContentSearchRequest;
import io.github.ankit1947.movie_recommendation_service.service.RecommendationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {
	private final RecommendationService recommendationService;

	public RecommendationController(RecommendationService recommendationService) {
		this.recommendationService = recommendationService;
	}

	@GetMapping("/search")
	public List<QdrantSearchResult> searchContent(@RequestParam String query) {
		return recommendationService.searchContent(query);
	}
}
