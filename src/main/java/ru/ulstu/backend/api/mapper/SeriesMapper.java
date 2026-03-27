package ru.ulstu.backend.api.mapper;

import java.util.List;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Component;

import ru.ulstu.backend.api.entity.Series;
import ru.ulstu.backend.api.entity.request.SeriesRq;
import ru.ulstu.backend.api.entity.response.SeriesRs;

@Component
public class SeriesMapper {
    private final DirectorMapper directorMapper;
    private final GenreMapper genreMapper;

    public SeriesMapper(DirectorMapper directorMapper, GenreMapper genreMapper) {
        this.directorMapper = directorMapper;
        this.genreMapper = genreMapper;
    }

    public SeriesRq toRqDto(String title, String description, String image, int directorId, int genreId) {
        final SeriesRq dto = new SeriesRq();
        dto.setTitle(title);
        dto.setDescription(description);
        dto.setImage(image);
        dto.setDirectorId(directorId);
        dto.setGenreId(genreId);
        return dto;
    }

    public SeriesRs toRsDto(Series entity) {
        final SeriesRs dto = new SeriesRs();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setDescription(entity.getDescription());
        dto.setImage(entity.getImage());
        dto.setDirector(directorMapper.toRsDto(entity.getDirector()));
        dto.setGenre(genreMapper.toRsDto(entity.getGenre()));
        return dto;
    }

    public List<SeriesRs> toRsListDto(Iterable<Series> entities) {
        return StreamSupport.stream(entities.spliterator(), false)
                .map(this::toRsDto)
                .toList();
    }
}
