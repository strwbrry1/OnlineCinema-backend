package ru.ulstu.backend.api.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import ru.ulstu.backend.api.entity.Episode;
import ru.ulstu.backend.api.entity.request.EpisodeRq;
import ru.ulstu.backend.api.entity.response.EpisodeRs;

@Component
public class EpisodeMapper {
    private final SeasonMapper seasonMapper;
    public EpisodeMapper(SeasonMapper seasonMapper) {
        this.seasonMapper = seasonMapper;
    }
    public EpisodeRs toRsDto(Episode entity) {
        final EpisodeRs dto = new EpisodeRs();
        dto.setId(entity.getId());
        dto.setNumber(entity.getNumber());
        dto.setTitle(entity.getTitle());
        dto.setDurationMin(entity.getDurationMin());
        dto.setSeason(seasonMapper.toRsDto(entity.getSeason()));
        return dto;
    }

    public EpisodeRq toRqDto(int number, String title, int durationMin, int seasonId) {
        final EpisodeRq dto = new EpisodeRq();
        dto.setNumber(number);
        dto.setTitle(title);
        dto.setDurationMin(durationMin);
        dto.setSeasonId(seasonId);
        return dto;
    }

    public List<EpisodeRs> toRsListDto(Iterable<Episode> entities) {
        return ((List<Episode>) entities).stream()
                .map(this::toRsDto)
                .toList();
    }
}
