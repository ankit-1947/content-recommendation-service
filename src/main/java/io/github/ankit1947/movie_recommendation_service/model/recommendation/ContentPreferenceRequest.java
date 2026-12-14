package io.github.ankit1947.movie_recommendation_service.model.recommendation;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class ContentPreferenceRequest {
	private Map<String, Object> preferences;
}
