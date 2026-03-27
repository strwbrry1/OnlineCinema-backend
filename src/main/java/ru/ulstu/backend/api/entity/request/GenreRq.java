package ru.ulstu.backend.api.entity.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class GenreRq {
    @NotBlank
    @JsonProperty("name")
    @Size(min = 1, max = 100)
    private String name;

    public GenreRq() { }
    public GenreRq(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
