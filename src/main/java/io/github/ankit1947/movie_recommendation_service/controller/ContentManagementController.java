package io.github.ankit1947.movie_recommendation_service.controller;

import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.service.ContentManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/contents")
public class ContentManagementController {

	@Autowired
	private  ContentManagementService contentManagementService;

	@PostMapping
	public ResponseEntity<Content> addContent(@RequestBody Content content) {
		return ResponseEntity.status(HttpStatus.CREATED).body(contentManagementService.addContent(content));
	}

	@GetMapping
	public List<Content> getAllContent() {
		return contentManagementService.getAllContent();
	}

	@GetMapping("/{id}")
	public Content getContentById(@PathVariable Long id) {
		return contentManagementService.getContentById(id);
	}

	@PutMapping("/{id}")
	public Content updateContent(@PathVariable Long id, @RequestBody Content content) {
		return contentManagementService.updateContent(id, content);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteContent(@PathVariable Long id) {
		contentManagementService.deleteContent(id);
		return ResponseEntity.noContent().build();
	}

	@PostMapping("/loadFile")
	public ResponseEntity<String> loadFile() {
		contentManagementService.loadFile();
		return ResponseEntity.status(HttpStatus.OK).body("Content loaded successfully");
	}


}
