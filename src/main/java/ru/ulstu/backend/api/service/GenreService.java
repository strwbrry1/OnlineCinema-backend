package ru.ulstu.backend.api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import ru.ulstu.backend.api.entity.Genre;
import ru.ulstu.backend.api.entity.request.GenreRq;
import ru.ulstu.backend.api.entity.response.GenreRs;
import ru.ulstu.backend.api.exception.NotFoundException;
import ru.ulstu.backend.api.mapper.GenreMapper;
import ru.ulstu.backend.api.repository.GenreRepository;

@Service
public class GenreService {
    private final GenreRepository repository;
    private final GenreMapper mapper;

    public GenreService(GenreRepository repository, GenreMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public Genre getEntity(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException(Genre.class, id));
    }

    @Transactional(readOnly = true)
    public List<GenreRs> getAll() {
        return mapper.toRsListDto(repository.findAll());
    }

    @Transactional(readOnly = true)
    public GenreRs get(int id) {
        return mapper.toRsDto(getEntity(id));
    }

    @Transactional
    public GenreRs create(GenreRq dto) {
        Genre entity = new Genre(dto.getName());
        entity = repository.save(entity);
        return mapper.toRsDto(entity);
    }

    @Transactional
    public GenreRs update(int id, GenreRq dto) {
        Genre entity = getEntity(id);
        entity.setName(dto.getName());
        entity = repository.save(entity);
        return mapper.toRsDto(entity);
    }

    @Transactional
    public GenreRs delete(int id) {
        Genre entity = getEntity(id);
        repository.delete(entity);
        return mapper.toRsDto(entity);
    }
}

