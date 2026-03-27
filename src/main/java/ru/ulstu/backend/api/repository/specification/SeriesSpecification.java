package ru.ulstu.backend.api.repository.specification;

import org.springframework.data.jpa.domain.Specification;

import ru.ulstu.backend.api.entity.Series;

public class SeriesSpecification {
    public static Specification<Series> hasGenre(Integer genreId) {
        return (root, query, cb) ->
                genreId == null
                        ? null
                        : cb.equal(root.get("genre").get("id"), genreId);
    }

    public static Specification<Series> hasDirector(Integer directorId) {
        return (root, query, cb) ->
                directorId == null
                        ? null
                        : cb.equal(root.get("director").get("id"), directorId);
    }
}
