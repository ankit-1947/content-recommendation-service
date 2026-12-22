package io.github.ankit1947.movie_recommendation_service.controller;

import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.model.QdrantSearchResult;
import io.github.ankit1947.movie_recommendation_service.service.RecommendationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RecommendationController.class)
class RecommendationControllerTest {
	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private RecommendationService recommendationService;

	@Test
	void searchContentPassesQueryToServiceAndReturnsMatches() throws Exception {
		Content content = new Content(
				1L, "Arrival", List.of("Amy Adams"), "Science fiction",
				"MOVIE", List.of("Science Fiction"), "English");
		QdrantSearchResult result = new QdrantSearchResult();
		result.setId(1L);
		result.setScore(0.95);
		result.setPayload(content);
		when(recommendationService.searchContent("contents_cosine", List.of(0.1, 0.2, 0.3)))
				.thenReturn(List.of(result));

		mockMvc.perform(get("/recommendations/search")
						.param("query", "thought-provoking science fiction"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].id").value(1))
				.andExpect(jsonPath("$[0].score").value(0.95))
				.andExpect(jsonPath("$[0].payload.title").value("Arrival"))
				.andExpect(jsonPath("$[0].payload.genres[0]").value("Science Fiction"));

		verify(recommendationService).searchContent("contents_cosine", List.of(0.1, 0.2, 0.3));
	}
}
