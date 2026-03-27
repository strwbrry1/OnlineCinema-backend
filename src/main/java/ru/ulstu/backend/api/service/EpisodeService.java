package ru.ulstu.backend.api.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import ru.ulstu.backend.api.entity.Episode;
import ru.ulstu.backend.api.entity.Season;
import ru.ulstu.backend.api.entity.request.EpisodeRq;
import ru.ulstu.backend.api.entity.response.EpisodeRs;
import ru.ulstu.backend.api.exception.NotFoundException;
import ru.ulstu.backend.api.mapper.EpisodeMapper;
import ru.ulstu.backend.api.repository.EpisodeRepository;

@Service
public class EpisodeService {
    private final EpisodeRepository repository;
    private final SeasonService seasonService;
    private final EpisodeMapper mapper;

    public EpisodeService(EpisodeRepository repository,
                          SeasonService seasonService,
                          EpisodeMapper mapper) {
        this.repository = repository;
        this.seasonService = seasonService;
        this.mapper = mapper;
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public Episode getEntity(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException(Episode.class, id));
    }

    @Transactional(readOnly = true)
    public List<EpisodeRs> getAll() {
        return mapper.toRsListDto(repository.findAll());
    }

    @Transactional(readOnly = true)
    public EpisodeRs get(int id) {
        return mapper.toRsDto(getEntity(id));
    }

    @Transactional(readOnly = true)
    public List<EpisodeRs> getBySeason(int seasonId) {
        return mapper.toRsListDto(repository.findBySeasonId(seasonId))
        .stream().sorted(Comparator.comparingInt(EpisodeRs::getNumber)).toList();

    }

    @Transactional
    public EpisodeRs create(EpisodeRq dto) {
        Season season = seasonService.getEntity(dto.getSeasonId());

        Episode episode = new Episode(
                dto.getNumber(),
                dto.getTitle(),
                dto.getDurationMin(),
                season
        );

        episode = repository.save(episode);
        return mapper.toRsDto(episode);
    }

    @Transactional
    public EpisodeRs update(int id, EpisodeRq dto) {
        Episode episode = getEntity(id);
        episode.setNumber(dto.getNumber());
        episode.setTitle(dto.getTitle());
        episode.setDurationMin(dto.getDurationMin());

        episode = repository.save(episode);
        return mapper.toRsDto(episode);
    }

    @Transactional
    public EpisodeRs delete(int id) {
        Episode episode = getEntity(id);
        repository.delete(episode);
        return mapper.toRsDto(episode);
    }
}
