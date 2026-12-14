package io.github.ankit1947.movie_recommendation_service.client;

import java.util.List;

public interface EmbeddingClient {
    List<List<Double>> getEmbeddings(List<String> texts);
}
