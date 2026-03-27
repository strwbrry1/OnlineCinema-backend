package ru.ulstu.backend.api.entity.response;

public class EpisodeRs {
    private int id;
    private int number;
    private String title;
    private int durationMin;
    private SeasonRs season;
    
    public SeasonRs getSeason() {
        return season;
    }
    public void setSeason(SeasonRs season) {
        this.season = season;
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
    public int getDurationMin() {
        return durationMin;
    }
    public void setDurationMin(int durationMin) {
        this.durationMin = durationMin;
    }


}
