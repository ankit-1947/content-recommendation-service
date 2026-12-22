package io.github.ankit1947.movie_recommendation_service.controller;

import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchResult;
import io.github.ankit1947.movie_recommendation_service.model.RecommendationResult;
import io.github.ankit1947.movie_recommendation_service.model.recommendation.ContentSearchRequest;
import io.github.ankit1947.movie_recommendation_service.service.RecommendationService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {
	private final RecommendationService recommendationService;

	public RecommendationController(RecommendationService recommendationService) {
		this.recommendationService = recommendationService;
	}

//	@GetMapping("/search")
//	public List<QdrantSearchResult> searchContent(@RequestParam String query) {
//		return recommendationService.searchContent(query);
//	}

	@PostMapping(
			value = "/search",
			consumes = MediaType.APPLICATION_JSON_VALUE,
			produces = MediaType.APPLICATION_JSON_VALUE
	)
	@ResponseBody
	public Map<String, List<RecommendationResult>> search(@RequestBody Map<String, String> request) {

		String query = request.get("query");
		return recommendationService.searchByMetrics(query);
	}


}
