package io.github.ankit1947.movie_recommendation_service.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class QdrantSearchResultWrapper {
    private List<QdrantSearchResult> points;
}
