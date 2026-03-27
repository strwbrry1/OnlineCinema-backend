package ru.ulstu.backend.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import ru.ulstu.backend.api.configuration.Constants;
import ru.ulstu.backend.api.entity.request.DirectorRq;
import ru.ulstu.backend.api.entity.response.DirectorRs;
import ru.ulstu.backend.api.service.DirectorService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping(Constants.API_URL + DirectorController.URL)
public class DirectorController {
    public static final String URL = "/director";
    private final DirectorService directorService;

    public DirectorController(DirectorService directorService) {
        this.directorService = directorService;
    }

    @GetMapping
    public List<DirectorRs> getAll() {
        return directorService.getAll();
    }

    @GetMapping("/{id}")
    public DirectorRs get(@PathVariable int id) {
        return directorService.get(id);
    }

    @PostMapping
    public DirectorRs create(@RequestBody @Valid DirectorRq dto) {
        return directorService.create(dto);
    }

    @PutMapping("/{id}")
    public DirectorRs update(@PathVariable int id, @RequestBody @Valid DirectorRq dto) {
        return directorService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public DirectorRs delete(@PathVariable int id) {
        return directorService.delete(id);
    }
}
