package ru.ulstu.backend.api.entity.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class EpisodeRq {
    @Positive
    private int number;
    @NotBlank
    private String title;
    @Positive
    private int durationMin;
    @Positive
    private int seasonId;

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
    public int getSeasonId() {
        return seasonId;
    }
    public void setSeasonId(int seasonId) {
        this.seasonId = seasonId;
    }
}
