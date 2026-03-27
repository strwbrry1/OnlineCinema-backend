package ru.ulstu.backend.api.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Series extends BaseEntity {
    @Column(nullable = false, length = 255)
    private String title;
    @Column(length = 600)
    private String description;
    
    @Lob
    @Column(nullable = false)
    private String image;

    @ManyToOne
    private Director director;
    @ManyToOne
    private Genre genre;

    @OneToMany(mappedBy = "series", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<Season> seasons = new ArrayList<>();

    public Series() {
        super();
    }

    public Series(
        String title, String desc, String image,
        Director director, Genre genre
        ) {
            this();
            this.title = title;
            this.description = desc;
            this.image = image;
            this.director = director;
            this.genre = genre;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String desc) {
        this.description = desc;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Director getDirector() {
        return this.director;
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    public Genre getGenre() {
        return this.genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }
}
