package ru.ulstu.backend.api.entity.response;

import java.util.List;


public class SeasonRs {
    private int id;
    private int number;
    private String title;
    private SeriesRs series;

    private List<EpisodeRs> episodes;

    public List<EpisodeRs> getEpisodes() {
        return episodes;
    }
    public void setEpisodes(List<EpisodeRs> episodes) {
        this.episodes = episodes;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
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

    public SeriesRs getSeries() {
        return series;
    }
    public void setSeries(SeriesRs series) {
        this.series = series;
    }
}
