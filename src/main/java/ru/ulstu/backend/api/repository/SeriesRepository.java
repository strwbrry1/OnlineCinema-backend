package ru.ulstu.backend.api.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import ru.ulstu.backend.api.entity.Series;
import ru.ulstu.backend.api.repository.projection.SeriesCountByGenre;
import ru.ulstu.backend.api.repository.projection.SeriesReport;

@Repository
public interface SeriesRepository extends JpaRepository<Series, Integer>, JpaSpecificationExecutor<Series> {

    Page<Series> findAll(Pageable pageable);

    @Query("""
        SELECT m.genre.name AS genre, COUNT(m) AS count
        FROM Series m
        GROUP BY m.genre.name
        ORDER BY COUNT(m) DESC
    """)
    List<SeriesCountByGenre> countMoviesGroupedByGenre();

    @Query("""
        SELECT m.id AS id,
            m.title AS title,
            m.director.name AS directorName,
            m.genre.name AS genreName
        FROM Series m
        WHERE (:genreName IS NULL OR lower(m.genre.name) = lower(:genreName))
        ORDER BY m.title
    """)
    List<SeriesReport> findMovieReport(@Param("genreName") String genreName);

}
