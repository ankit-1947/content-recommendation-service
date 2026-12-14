package io.github.ankit1947.movie_recommendation_service.controller;

import io.github.ankit1947.movie_recommendation_service.model.Content;
import io.github.ankit1947.movie_recommendation_service.service.ContentManagementService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.mockito.ArgumentCaptor;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ContentManagementController.class)
class ContentManagementControllerTest {
	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private ContentManagementService contentManagementService;

	@Test
	void addContentDelegatesAndReturnsCreatedContent() throws Exception {
		Content expectedContent = createContent();
		when(contentManagementService.addContent(any(Content.class))).thenReturn(expectedContent);

		mockMvc.perform(post("/movies")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"id":1,"title":"Arrival","actors":["Amy Adams"],"description":"Science fiction","contentType":"MOVIE","genre":"Science Fiction","lang":"English"}
								"""))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.title").value("Arrival"));

		ArgumentCaptor<Content> contentCaptor = ArgumentCaptor.forClass(Content.class);
		verify(contentManagementService).addContent(contentCaptor.capture());
		assertContentEquals(expectedContent, contentCaptor.getValue());
	}

	@Test
	void getAllContentDelegatesToService() throws Exception {
		when(contentManagementService.getAllContent()).thenReturn(List.of(createContent()));

		mockMvc.perform(get("/movies"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].title").value("Arrival"));

		verify(contentManagementService).getAllContent();
	}

	@Test
	void getContentByIdDelegatesToService() throws Exception {
		when(contentManagementService.getContentById(1L)).thenReturn(createContent());

		mockMvc.perform(get("/movies/1"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1));

		verify(contentManagementService).getContentById(1L);
	}

	@Test
	void updateContentDelegatesToService() throws Exception {
		Content expectedContent = createContent();
		when(contentManagementService.updateContent(eq(1L), any(Content.class))).thenReturn(expectedContent);

		mockMvc.perform(put("/movies/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"id":1,"title":"Arrival","actors":["Amy Adams"],"description":"Science fiction","contentType":"MOVIE","genre":"Science Fiction","lang":"English"}
								"""))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("Arrival"));

		ArgumentCaptor<Content> contentCaptor = ArgumentCaptor.forClass(Content.class);
		verify(contentManagementService).updateContent(eq(1L), contentCaptor.capture());
		assertContentEquals(expectedContent, contentCaptor.getValue());
	}

	@Test
	void deleteContentDelegatesAndReturnsNoContent() throws Exception {
		mockMvc.perform(delete("/movies/1"))
				.andExpect(status().isNoContent())
				.andExpect(content().string(""));

		verify(contentManagementService).deleteContent(1L);
	}

	private void assertContentEquals(Content expected, Content actual) {
		assertEquals(expected.getId(), actual.getId());
		assertEquals(expected.getTitle(), actual.getTitle());
		assertEquals(expected.getActors(), actual.getActors());
		assertEquals(expected.getDescription(), actual.getDescription());
		assertEquals(expected.getContentType(), actual.getContentType());
		assertEquals(expected.getGenres(), actual.getGenres());
		assertEquals(expected.getLang(), actual.getLang());
	}

	private Content createContent() {
		return new Content(1L, "Arrival", List.of("Amy Adams"), "Science fiction",
				"MOVIE", Arrays.asList("Science Fiction"), "English");
	}
}
