package ru.ulstu.backend.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import ru.ulstu.backend.api.configuration.Constants;
import ru.ulstu.backend.api.entity.request.SeriesRq;
import ru.ulstu.backend.api.entity.response.SeriesRs;
import ru.ulstu.backend.api.repository.projection.SeriesCountByGenre;
import ru.ulstu.backend.api.repository.projection.SeriesReport;
import ru.ulstu.backend.api.service.SeriesService;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping(Constants.API_URL + SeriesController.URL)
public class SeriesController {
    public static final String URL = "/series";
    private final SeriesService seriesService;

    public SeriesController(SeriesService seriesService) {
        this.seriesService = seriesService;
    }

    @GetMapping("/paged")
    public Page<SeriesRs> getPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) Integer genreId,
            @RequestParam(required = false) Integer directorId
    ) {
        return seriesService.getPage(page, size, sort, genreId, directorId);
    }

    @GetMapping
    public List<SeriesRs> getAll(
            @RequestParam(required = false) Integer genreId,
            @RequestParam(required = false) Integer directorId
    ) {
        return seriesService.getAll(genreId, directorId);
    }

    @GetMapping("/{id}")
    public SeriesRs get(@PathVariable int id) {
        return seriesService.get(id);
    }

    @PostMapping
    public SeriesRs create(@RequestBody @Valid SeriesRq dto) {
        return seriesService.create(dto);
    }

    @PutMapping("/{id}")
    public SeriesRs update(@PathVariable int id, @RequestBody @Valid SeriesRq dto) {
        return seriesService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public SeriesRs delete(@PathVariable int id) {
        return seriesService.delete(id);
    }

    @GetMapping("/byGenre")
    public List<SeriesCountByGenre> seriesCountByGenre() {
        return seriesService.getMoviesCountByGenre();
    }

    @GetMapping("/report")
    public List<SeriesReport> moviesReport(@RequestParam String genre) {
        return seriesService.getMovieReport(genre);
    }
}
