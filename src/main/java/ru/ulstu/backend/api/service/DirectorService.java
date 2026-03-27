package ru.ulstu.backend.api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import ru.ulstu.backend.api.entity.Director;
import ru.ulstu.backend.api.entity.request.DirectorRq;
import ru.ulstu.backend.api.entity.response.DirectorRs;
import ru.ulstu.backend.api.exception.NotFoundException;
import ru.ulstu.backend.api.mapper.DirectorMapper;
import ru.ulstu.backend.api.repository.DirectorRepository;

@Service
public class DirectorService {
    private final DirectorRepository repository;
    private final DirectorMapper mapper;

    public DirectorService(DirectorRepository repository, DirectorMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public Director getEntity(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException(Director.class, id));
    }

    @Transactional(readOnly = true)
    public List<DirectorRs> getAll() {
        return mapper.toRsListDto(repository.findAll());
    }

    @Transactional(readOnly = true)
    public DirectorRs get(int id) {
        return mapper.toRsDto(getEntity(id));
    }

    @Transactional
    public DirectorRs create(DirectorRq dto) {
        Director entity = new Director(dto.getName());
        entity = repository.save(entity);
        return mapper.toRsDto(entity);
    }

    @Transactional
    public DirectorRs update(int id, DirectorRq dto) {
        Director entity = getEntity(id);
        entity.setName(dto.getName());
        entity = repository.save(entity);
        return mapper.toRsDto(entity);
    }

    @Transactional
    public DirectorRs delete(int id) {
        Director entity = getEntity(id);
        repository.delete(entity);
        return mapper.toRsDto(entity);
    }
}
