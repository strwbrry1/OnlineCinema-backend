package ru.ulstu.backend;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import ru.ulstu.backend.api.entity.request.SeriesRq;
import ru.ulstu.backend.api.entity.response.SeriesRs;
import ru.ulstu.backend.api.entity.response.GenreRs;
import ru.ulstu.backend.api.entity.response.DirectorRs;
import ru.ulstu.backend.api.exception.NotFoundException;
import ru.ulstu.backend.api.mapper.SeriesMapper;
import ru.ulstu.backend.api.mapper.DirectorMapper;
import ru.ulstu.backend.api.mapper.GenreMapper;
import ru.ulstu.backend.api.service.SeriesService;
import ru.ulstu.backend.api.service.GenreService;
import ru.ulstu.backend.api.service.DirectorService;

@SpringBootTest
@TestMethodOrder(OrderAnnotation.class)
public class MovieServiceTests {

    @Autowired
    private SeriesService movieService;
    @Autowired
    private GenreService genreService;
    @Autowired
    private DirectorService directorService;
    @Autowired
    private SeriesMapper movieMapper;
    @Autowired
    private GenreMapper genreMapper;
    @Autowired
    private DirectorMapper directorMapper;

    private static int genreId;
    private static int directorId;

    @Test
    @Order(1)
    void prepareDependencies() {
        GenreRs genre = genreService.create(genreMapper.toRqDto("Drama"));
        DirectorRs director = directorService.create(directorMapper.toRqDto("Balabanov"));

        genreId = genre.getId();
        directorId = director.getId();

        Assertions.assertTrue(genreId > 0);
        Assertions.assertTrue(directorId > 0);
    }

    @Test
    @Order(2)
    void getNotFoundTest() {
        Assertions.assertThrows(NotFoundException.class, () -> movieService.get(999));
    }

    @Test
    @Order(3)
    void createTest() {
        SeriesRq rq = movieMapper.toRqDto("Brat", "test", "img", directorId, genreId);

        SeriesRs created = movieService.create(rq);
        Assertions.assertEquals("Brat", created.getTitle());
        Assertions.assertEquals("Balabanov", created.getDirector().getName());
        Assertions.assertEquals("Drama", created.getGenre().getName());
        Assertions.assertEquals(1, movieService.getAll().size());
    }

    @Test
    @Order(4)
    void updateTest() {
        SeriesRq rq = movieMapper.toRqDto("Brat 2", "Continuation", "img", directorId, genreId);

        SeriesRs updated = movieService.update(1, rq);

        Assertions.assertEquals("Brat 2", updated.getTitle());
        Assertions.assertEquals("Continuation", updated.getDescription());
        Assertions.assertEquals(1, movieService.getAll().size());

        SeriesRs fetched = movieService.get(1);
        Assertions.assertEquals(updated.getId(), fetched.getId());
        Assertions.assertEquals(updated.getTitle(), fetched.getTitle());
    }

    @Test
    @Order(5)
    void deleteTest() {
        movieService.delete(1);
        Assertions.assertEquals(0, movieService.getAll().size());

        SeriesRq rq = movieMapper.toRqDto("Interstellar", "space", "img", directorId, genreId);

        SeriesRs created = movieService.create(rq);
        Assertions.assertEquals(1, movieService.getAll().size());
        Assertions.assertTrue(created.getId() > 1);
    }
}
