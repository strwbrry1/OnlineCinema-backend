package ru.ulstu.backend.api.mapper;

import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Component;

import ru.ulstu.backend.api.entity.Director;
import ru.ulstu.backend.api.entity.request.DirectorRq;
import ru.ulstu.backend.api.entity.response.DirectorRs;

@Component
public class DirectorMapper {

    public DirectorRq toRqDto(String name) {
        final DirectorRq dto = new DirectorRq();
        dto.setName(name);
        return dto;
    }

    public DirectorRs toRsDto(Director entity) {
        final DirectorRs dto = new DirectorRs();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        return dto;
    }

    public List<DirectorRs> toRsListDto(Iterable<Director> entities) {
        return StreamSupport.stream(entities.spliterator(), false)
                .map(this::toRsDto)
                .toList();
    }
}
