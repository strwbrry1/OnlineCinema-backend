package ru.ulstu.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ru.ulstu.backend.api.mapper.DirectorMapper;
import ru.ulstu.backend.api.mapper.GenreMapper;
import ru.ulstu.backend.api.mapper.SeriesMapper;
import ru.ulstu.backend.api.service.DirectorService;
import ru.ulstu.backend.api.service.GenreService;
import ru.ulstu.backend.api.service.SeriesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.*;


import java.util.Objects;

@SpringBootApplication
public class BackendApplication implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(BackendApplication.class);

    private final DirectorService directorService;
    private final DirectorMapper directorMapper;
    private final GenreService genreService;
    private final GenreMapper genreMapper;
    private final SeriesService movieService;
    private final SeriesMapper movieMapper;

    public BackendApplication(
            DirectorService directorService, DirectorMapper directorMapper,
            GenreService genreService, GenreMapper genreMapper,
            SeriesService movieService, SeriesMapper movieMapper) {
        this.directorService = directorService;
        this.directorMapper = directorMapper;
        this.genreService = genreService;
        this.genreMapper = genreMapper;
        this.movieService = movieService;
        this.movieMapper = movieMapper;
    }

    @Override
    public void run(String... args) {
        if (args.length > 0 && Objects.equals("--populate", args[0])) {
            populateData();
        }
    }

    private void populateData() {
        log.info("=== Creating default genres ===");
        var genre1 = genreService.create(genreMapper.toRqDto("Боевик"));
        var genre2 = genreService.create(genreMapper.toRqDto("Драма"));
        var genre3 = genreService.create(genreMapper.toRqDto("Фантастика"));

        log.info("=== Creating default directors ===");
        var dir1 = directorService.create(directorMapper.toRqDto("Кристофер Нолан"));
        var dir2 = directorService.create(directorMapper.toRqDto("Алексей Балабанов"));
        var dir3 = directorService.create(directorMapper.toRqDto("Скотт Ридли"));

        log.info("=== Creating default movies ===");
        movieService.create(movieMapper.toRqDto(
                "Марсианин",
                "Марсианское выживание.",
                "пикча",
                dir1.getId(),
                genre1.getId()
        ));
        movieService.create(movieMapper.toRqDto(
                "Брат",
                "Московская суета.",
                "пикча",
                dir2.getId(),
                genre2.getId()
        ));
        movieService.create(movieMapper.toRqDto(
                "Самый лучший фильм",
                "Который еще не сняли.",
                "пикча",
                dir3.getId(),
                genre3.getId()
        ));

        log.info("=== Default data successfully populated! ===");
    }

    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
    }
}

