package io.github.ankit1947.movie_recommendation_service;

import io.github.ankit1947.movie_recommendation_service.service.ContentManagementService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class MovieRecommendationServiceApplicationTests {

	@MockitoBean
	ContentManagementService contentManagementService;

	@Test
	void contextLoads() {
	}

}
