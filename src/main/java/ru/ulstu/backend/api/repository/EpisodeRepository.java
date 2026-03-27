package ru.ulstu.backend.api.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import ru.ulstu.backend.api.entity.Episode;

@Repository
public interface EpisodeRepository extends JpaRepository<Episode, Integer> {
    @Query("""
        SELECT s.episodes
        FROM Season s
        WHERE s.id = :seasonId
    """)
    List<Episode> findBySeasonId(int seasonId);
}
