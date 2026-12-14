package io.github.ankit1947.movie_recommendation_service.service.impl;

import io.github.ankit1947.movie_recommendation_service.client.EmbeddingClient;
import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.service.EmbeddingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmbeddingServiceImpl implements EmbeddingService {

    @Autowired
    EmbeddingClient embeddingClient;

    @Override
    public List<Double> getEmbeddings(String text) {
        return embeddingClient.getEmbeddings(List.of(text)).get(0);
    }

    @Override
    public List<List<Double>> getEmbeddings(List<String> texts) {
        return embeddingClient.getEmbeddings(texts);
    }

}
