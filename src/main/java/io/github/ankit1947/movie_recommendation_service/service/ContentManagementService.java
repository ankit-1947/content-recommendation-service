package io.github.ankit1947.movie_recommendation_service.service;

import io.github.ankit1947.movie_recommendation_service.model.Content;

import java.util.List;

public interface ContentManagementService {

	Content addContent(Content content);

	void loadFile();

	List<Content> getAllContent();

	Content getContentById(Long id);

	Content updateContent(Long id, Content content);

	void deleteContent(Long id);
}
