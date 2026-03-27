package ru.ulstu.backend.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import ru.ulstu.backend.api.configuration.Constants;
import ru.ulstu.backend.api.entity.request.EpisodeRq;
import ru.ulstu.backend.api.entity.response.EpisodeRs;
import ru.ulstu.backend.api.service.EpisodeService;

@RestController
@RequestMapping(Constants.API_URL + EpisodeController.URL)
public class EpisodeController {
    public static final String URL = "/episodes";
    private final EpisodeService episodeService;

    public EpisodeController(EpisodeService episodeService) {
        this.episodeService = episodeService;
    }

    @GetMapping
    public List<EpisodeRs> getAll() {
        return episodeService.getAll();
    }

    @GetMapping("/{id}")
    public EpisodeRs get(@PathVariable int id) {
        return episodeService.get(id);
    }

    @GetMapping("/bySeason/{seasonId}")
    public List<EpisodeRs> getBySeason(@PathVariable int seasonId) {
        return episodeService.getBySeason(seasonId);
    }

    @PostMapping
    public EpisodeRs create(@RequestBody @Valid EpisodeRq dto) {
        return episodeService.create(dto);
    }

    @PutMapping("/{id}")
    public EpisodeRs update(@PathVariable int id,
                            @RequestBody @Valid EpisodeRq dto) {
        return episodeService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public EpisodeRs delete(@PathVariable int id) {
        return episodeService.delete(id);
    }
}
