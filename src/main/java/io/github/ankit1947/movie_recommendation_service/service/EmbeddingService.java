package io.github.ankit1947.movie_recommendation_service.service;

import java.util.List;

public interface EmbeddingService {

    List<Double> getEmbeddings(String text);

    List<List<Double>> getEmbeddings(List<String> texts);
}
