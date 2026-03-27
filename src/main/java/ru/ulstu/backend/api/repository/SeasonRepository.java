package ru.ulstu.backend.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import ru.ulstu.backend.api.entity.Season;

@Repository
public interface SeasonRepository extends JpaRepository<Season, Integer> {
    @Query("""
        SELECT m.seasons
        FROM Series m
        WHERE m.id = :seriesId
    """)
    List<Season> findBySeriesId(int seriesId);
}
