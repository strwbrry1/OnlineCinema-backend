package ru.ulstu.backend.api.mapper;

import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Component;

import ru.ulstu.backend.api.entity.Genre;
import ru.ulstu.backend.api.entity.request.GenreRq;
import ru.ulstu.backend.api.entity.response.GenreRs;

@Component
public class GenreMapper {

    public GenreRq toRqDto(String name) {
        final GenreRq dto = new GenreRq();
        dto.setName(name);
        return dto;
    }

    public GenreRs toRsDto(Genre entity) {
        final GenreRs dto = new GenreRs();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        return dto;
    }

    public List<GenreRs> toRsListDto(Iterable<Genre> entities) {
        return StreamSupport.stream(entities.spliterator(), false)
                .map(this::toRsDto)
                .toList();
    }
}
