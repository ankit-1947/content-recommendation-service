package io.github.ankit1947.movie_recommendation_service.model;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class QdrantPoint {
    private Long id;
    private List<Double> vector;
    private Content payload;
}
