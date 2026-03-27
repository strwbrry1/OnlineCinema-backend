package ru.ulstu.backend.api.entity.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class SeasonRq {
    @Positive
    private int number;
    @NotBlank
    private String title;
    @NotNull
    @Positive
    private int seriesId;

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
    public int getSeriesId() {
        return seriesId;
    }
    public void setSeriesId(int seriesId) {
        this.seriesId = seriesId;
    }
}
