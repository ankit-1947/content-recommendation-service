package io.github.ankit1947.movie_recommendation_service.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Content {
	private Long id;
	private String title;
	private List<String> actors;
	private String description;
	private String contentType;
	private List<String> genres;
	private String lang;
    private String posterUrl;
    private String backdropUrl;


	public Content() {
	}

    public Content(Long id, String title, List<String> actors, String description, String contentType, List<String> genres, String lang, String posterUrl, String backdropUrl) {
        this.id = id;
        this.title = title;
        this.actors = actors;
        this.description = description;
        this.contentType = contentType;
        this.genres = genres;
        this.lang = lang;
        this.posterUrl = posterUrl;
        this.backdropUrl = backdropUrl;
    }

    public <E> Content(long l, String arrival, List<E> amyAdams, String scienceFiction, String movie, List<E> scienceFiction1, String english) {
        
    }
}
