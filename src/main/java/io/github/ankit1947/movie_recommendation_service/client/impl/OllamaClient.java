package io.github.ankit1947.movie_recommendation_service.client.impl;

import io.github.ankit1947.movie_recommendation_service.client.EmbeddingClient;
import io.github.ankit1947.movie_recommendation_service.client.dto.EmbeddingRequest;
import io.github.ankit1947.movie_recommendation_service.client.dto.EmbeddingResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class OllamaClient implements EmbeddingClient {

    private final RestClient restClient;
    private final String model;


    OllamaClient(@Value("${ollama.base-url}") String baseUrl,
                 @Value("${ollama.model}") String model){

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();

        this.model = model;

    }


    @Override
    public List<List<Double>> getEmbeddings(List<String> texts) {

        EmbeddingRequest request = new EmbeddingRequest();
        request.setModel(model);
        request.setInput(texts);


        EmbeddingResponse response = restClient.post()
                .uri("/api/embed")
                .body(request)
                .retrieve()
                .body(EmbeddingResponse.class);

        if (response == null || response.getEmbeddings() == null) {
            throw new IllegalStateException("Invalid response from Ollama");
        }

        return response.getEmbeddings();
    }

}
