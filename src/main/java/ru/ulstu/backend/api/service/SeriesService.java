package ru.ulstu.backend.api.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import ru.ulstu.backend.api.entity.Director;
import ru.ulstu.backend.api.entity.Genre;
import ru.ulstu.backend.api.entity.Series;
import ru.ulstu.backend.api.entity.request.SeriesRq;
import ru.ulstu.backend.api.entity.response.SeriesRs;
import ru.ulstu.backend.api.exception.NotFoundException;
import ru.ulstu.backend.api.mapper.SeriesMapper;
import ru.ulstu.backend.api.repository.SeriesRepository;
import ru.ulstu.backend.api.repository.projection.SeriesCountByGenre;
import ru.ulstu.backend.api.repository.projection.SeriesReport;
import ru.ulstu.backend.api.repository.specification.SeriesSpecification;

@Service
public class SeriesService {
    private final SeriesRepository repository;
    private final DirectorService directorService;
    private final GenreService genreService;
    private final SeriesMapper mapper;

    public SeriesService(SeriesRepository repository,
                        DirectorService directorService,
                        GenreService genreService,
                        SeriesMapper mapper) {
        this.repository = repository;
        this.directorService = directorService;
        this.genreService = genreService;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
        public Page<SeriesRs> getPage(
                int page,
                int size,
                String sort,
                Integer genreId,
                Integer directorId
        ) {
            // сортировка
            Sort sortObj = Sort.by("id"); // default
            if (sort != null && !sort.isEmpty()) {
                String[] parts = sort.split(",");
                sortObj = Sort.by(Sort.Direction.fromString(parts[1]), parts[0]);
            }

            Pageable pageable = PageRequest.of(page, size, sortObj);

            // фильтры
            Specification<Series> spec = Specification.unrestricted();
            spec = spec.and(SeriesSpecification.hasGenre(genreId));
            spec = spec.and(SeriesSpecification.hasDirector(directorId));

            return repository
                    .findAll(spec, pageable)
                    .map(mapper::toRsDto);
        }

    @Transactional(propagation = Propagation.MANDATORY)
    public Series getEntity(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException(Series.class, id));
    }

    @Transactional(readOnly = true)
    public List<SeriesRs> getAll(Integer genreId, Integer directorId) {
    Specification<Series> spec = Specification.unrestricted();

    spec = spec.and(SeriesSpecification.hasGenre(genreId));
    spec = spec.and(SeriesSpecification.hasDirector(directorId));

    return repository.findAll(spec).stream()
            .map(mapper::toRsDto)
            .toList();
}

    @Transactional(readOnly = true)
    public SeriesRs get(int id) {
        return mapper.toRsDto(getEntity(id));
    }

    @Transactional
    public SeriesRs create(SeriesRq dto) {
        final Director director = directorService.getEntity(dto.getDirectorId());
        final Genre genre = genreService.getEntity(dto.getGenreId());

        Series entity = new Series(
                dto.getTitle(),
                dto.getDescription(),
                dto.getImage(),
                director,
                genre
        );

        entity = repository.save(entity);
        return mapper.toRsDto(entity);
    }

    @Transactional
    public SeriesRs update(int id, SeriesRq dto) {
        Series entity = getEntity(id);
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setImage(dto.getImage());
        entity.setDirector(directorService.getEntity(dto.getDirectorId()));
        entity.setGenre(genreService.getEntity(dto.getGenreId()));

        entity = repository.save(entity);
        return mapper.toRsDto(entity);
    }

    @Transactional
    public SeriesRs delete(int id) {
        Series entity = getEntity(id);
        repository.delete(entity);
        return mapper.toRsDto(entity);
    }

    @Transactional(readOnly = true)
    public List<SeriesCountByGenre> getMoviesCountByGenre() {
        return repository.countMoviesGroupedByGenre();
    }

    @Transactional(readOnly = true)
    public List<SeriesReport> getMovieReport(String genreName) {
        return repository.findMovieReport(genreName);
    }

}
