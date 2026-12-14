package io.github.ankit1947.movie_recommendation_service.model.recommendation;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ContentGenreRequest {
	private List<String> genres;
}
