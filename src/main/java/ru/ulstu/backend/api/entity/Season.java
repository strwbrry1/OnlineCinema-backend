package ru.ulstu.backend.api.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Positive;

@Entity
public class Season extends BaseEntity {
    @Column
    @Positive
    private int number;          // номер сезона
    @Column(nullable = false, length = 255)
    private String title;

    @ManyToOne(optional = false)
    private Series series;

    @OneToMany(mappedBy = "season", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<Episode> episodes;

    public Season() {
        super();
    }

    public Season(@Positive int number, String title, Series series) {
        this.number = number;
        this.title = title;
        this.series = series;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Series getSeries() {
        return series;
    }

    public void setSeries(Series series) {
        this.series = series;
    }

}
