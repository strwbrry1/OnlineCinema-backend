package ru.ulstu.backend.api.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import ru.ulstu.backend.api.entity.Season;
import ru.ulstu.backend.api.entity.request.SeasonRq;
import ru.ulstu.backend.api.entity.response.SeasonRs;

@Component
public class SeasonMapper {
    private final SeriesMapper seriesMapper;
    public SeasonMapper(SeriesMapper seriesMapper) {
        this.seriesMapper = seriesMapper;
    }

    public SeasonRq toRqDto(int number, String title, int seriesId) {
        final SeasonRq dto = new SeasonRq();
        dto.setNumber(number);
        dto.setTitle(title);
        dto.setSeriesId(seriesId);
        return dto;
    }

    public SeasonRs toRsDto(Season entity) {
        final SeasonRs dto = new SeasonRs();
        dto.setId(entity.getId());
        dto.setNumber(entity.getNumber());
        dto.setTitle(entity.getTitle());
        dto.setSeries(seriesMapper.toRsDto(entity.getSeries()));
        return dto;
    }

    public List<SeasonRs> toRsListDto(Iterable<Season> entities) {
        return ((List<Season>) entities).stream()
                .map(this::toRsDto)
                .toList();
    }
}
