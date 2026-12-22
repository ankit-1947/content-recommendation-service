package io.github.ankit1947.movie_recommendation_service.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecommendationResult {

    private Long id;
    private Double score;
    private Content content;
}
