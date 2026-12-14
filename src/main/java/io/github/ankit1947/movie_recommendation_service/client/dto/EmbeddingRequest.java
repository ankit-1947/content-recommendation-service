package io.github.ankit1947.movie_recommendation_service.client.dto;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class EmbeddingRequest {

    private String model;
    private List<String> input;
}
