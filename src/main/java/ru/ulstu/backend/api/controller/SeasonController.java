package ru.ulstu.backend.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import ru.ulstu.backend.api.configuration.Constants;
import ru.ulstu.backend.api.entity.request.SeasonRq;
import ru.ulstu.backend.api.entity.response.SeasonRs;
import ru.ulstu.backend.api.service.SeasonService;

@RestController
@RequestMapping(Constants.API_URL + SeasonController.URL)
public class SeasonController {

    public static final String URL = "/seasons";
    private final SeasonService seasonService;

    public SeasonController(SeasonService seasonService) {
        this.seasonService = seasonService;
    }

    @GetMapping
    public List<SeasonRs> getAll() {
        return seasonService.getAll();
    }

    @GetMapping("/{id}")
    public SeasonRs get(@PathVariable int id) {
        return seasonService.get(id);
    }

    @GetMapping("/bySeries/{seriesId}")
    public List<SeasonRs> getBySeries(@PathVariable int seriesId) {
        return seasonService.getBySeries(seriesId);
    }

    @PostMapping
    public SeasonRs create(@RequestBody @Valid SeasonRq dto) {
        return seasonService.create(dto);
    }

    @PutMapping("/{id}")
    public SeasonRs update(@PathVariable int id,
                           @RequestBody @Valid SeasonRq dto) {
        return seasonService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public SeasonRs delete(@PathVariable int id) {
        return seasonService.delete(id);
    }
}
