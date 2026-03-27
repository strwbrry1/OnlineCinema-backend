package ru.ulstu.backend.api.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity
public class Director extends BaseEntity {
    @Column(nullable = false, length = 100)
    private String name;

    @OneToMany(mappedBy = "director", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<Series> series = new ArrayList<>();

    public Director() {
        super();
    }

    public Director(String name) {
        this();
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
