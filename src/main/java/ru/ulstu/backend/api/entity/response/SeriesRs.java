package ru.ulstu.backend.api.entity.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SeriesRs {
    private int id;
    private String title;
    private String description;
    @JsonProperty("img")
    private String image;

    private DirectorRs director;
    private GenreRs genre;
    private List<SeasonRs> seasons;

    public List<SeasonRs> getSeasons() {
        return seasons;
    }

    public void setSeasons(List<SeasonRs> seasons) {
        this.seasons = seasons;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public DirectorRs getDirector() {
        return director;
    }

    public void setDirector(DirectorRs director) {
        this.director = director;
    }

    public GenreRs getGenre() {
        return genre;
    }

    public void setGenre(GenreRs genre) {
        this.genre = genre;
    }
}

