package io.github.ankit1947.movie_recommendation_service.repository;

import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.model.QdrantPoint;

import java.util.List;
import java.util.Optional;

public interface ContentRepository {

	Content save(Content content,List<Double> embedding);

	List<Content> findAll();

	Optional<Content> findById(Long id);

	void deleteById(Long id);
}
