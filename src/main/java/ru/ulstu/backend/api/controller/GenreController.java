package ru.ulstu.backend.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import ru.ulstu.backend.api.configuration.Constants;
import ru.ulstu.backend.api.entity.request.GenreRq;
import ru.ulstu.backend.api.entity.response.GenreRs;
import ru.ulstu.backend.api.service.GenreService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping(Constants.API_URL + GenreController.URL)
public class GenreController {
    public static final String URL = "/genre";
    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping
    public List<GenreRs> getAll() {
        return genreService.getAll();
    }

    @GetMapping("/{id}")
    public GenreRs get(@PathVariable int id) {
        return genreService.get(id);
    }

    @PostMapping
    public GenreRs create(@RequestBody @Valid GenreRq dto) {
        return genreService.create(dto);
    }

    @PutMapping("/{id}")
    public GenreRs update(@PathVariable int id, @RequestBody @Valid GenreRq dto) {
        return genreService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public GenreRs delete(@PathVariable int id) {
        return genreService.delete(id);
    }
}
