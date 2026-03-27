package ru.ulstu.backend.api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Positive;

@Entity
public class Episode extends BaseEntity {
    @Column(nullable = false)
    @Positive
    private int number;          // номер серии
    @Column(nullable = false, length = 255)
    private String title;
    @Column(nullable = false)
    @Positive
    private int durationMin;

    @ManyToOne(optional = false)
    private Season season;

    public Episode(@Positive int number, String title, @Positive int durationMin, Season season) {
        this.number = number;
        this.title = title;
        this.durationMin = durationMin;
        this.season = season;
    }

    public Episode() {
        super();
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

    public int getDurationMin() {
        return durationMin;
    }

    public void setDurationMin(int durationMin) {
        this.durationMin = durationMin;
    }
    
    public Season getSeason() {
        return season;
    }

    public void setSeason(Season season) {
        this.season = season;
    }
}
