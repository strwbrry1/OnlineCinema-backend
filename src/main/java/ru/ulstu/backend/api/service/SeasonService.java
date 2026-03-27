package ru.ulstu.backend.api.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import ru.ulstu.backend.api.entity.Season;
import ru.ulstu.backend.api.entity.Series;
import ru.ulstu.backend.api.entity.request.SeasonRq;
import ru.ulstu.backend.api.entity.response.SeasonRs;
import ru.ulstu.backend.api.exception.NotFoundException;
import ru.ulstu.backend.api.mapper.SeasonMapper;
import ru.ulstu.backend.api.repository.SeasonRepository;

@Service
public class SeasonService {

    private final SeasonRepository repository;
    private final SeriesService seriesService;
    private final SeasonMapper mapper;

    public SeasonService(SeasonRepository repository,
                         SeriesService seriesService,
                         SeasonMapper mapper) {
        this.repository = repository;
        this.seriesService = seriesService;
        this.mapper = mapper;
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public Season getEntity(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException(Season.class, id));
    }

    @Transactional(readOnly = true)
    public List<SeasonRs> getAll() {
        return mapper.toRsListDto(repository.findAll());
    }

    @Transactional(readOnly = true)
    public SeasonRs get(int id) {
        return mapper.toRsDto(getEntity(id));
    }

    @Transactional(readOnly = true)
    public List<SeasonRs> getBySeries(int seriesId) {
        return mapper.toRsListDto(repository.findBySeriesId(seriesId))
        .stream().sorted(Comparator.comparingInt(SeasonRs::getNumber)).toList();
    }

    @Transactional
    public SeasonRs create(SeasonRq dto) {
        Series series = seriesService.getEntity(dto.getSeriesId());

        Season season = new Season(
                dto.getNumber(),
                dto.getTitle(),
                series
        );

        season = repository.save(season);
        return mapper.toRsDto(season);
    }

    @Transactional
    public SeasonRs update(int id, SeasonRq dto) {
        Season season = getEntity(id);
        season.setNumber(dto.getNumber());
        season.setTitle(dto.getTitle());

        season = repository.save(season);
        return mapper.toRsDto(season);
    }

    @Transactional
    public SeasonRs delete(int id) {
        Season season = getEntity(id);
        repository.delete(season);
        return mapper.toRsDto(season);
    }
}

