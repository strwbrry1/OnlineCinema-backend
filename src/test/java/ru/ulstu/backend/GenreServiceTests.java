package ru.ulstu.backend;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import ru.ulstu.backend.api.entity.response.GenreRs;
import ru.ulstu.backend.api.exception.NotFoundException;
import ru.ulstu.backend.api.mapper.GenreMapper;
import ru.ulstu.backend.api.service.GenreService;

@SpringBootTest
@TestMethodOrder(OrderAnnotation.class)
public class GenreServiceTests {
    @Autowired
    private GenreService service;
    @Autowired
    private GenreMapper mapper;

    @Test
    void getTest() {
        Assertions.assertThrows(NotFoundException.class, () -> service.get(0));
    }

    @Test
    @Order(1)
    void createTest() {
        service.create(mapper.toRqDto("Drama"));
        service.create(mapper.toRqDto("Action"));
        final GenreRs last = service.create(mapper.toRqDto("Thriller"));

        Assertions.assertEquals(3, service.getAll().size());

        final GenreRs cmpEntity = service.get(3);
        Assertions.assertEquals(last.getId(), cmpEntity.getId());
        Assertions.assertEquals(last.getName(), cmpEntity.getName());
    }

    @Test
    @Order(2)
    void updateTest() {
        final String test = "TEST";
        final GenreRs entity = service.get(3);
        final String oldName = entity.getName();
        final GenreRs newEntity = service.update(3, mapper.toRqDto(test));

        Assertions.assertEquals(3, service.getAll().size());
        Assertions.assertEquals(test, newEntity.getName());
        Assertions.assertNotEquals(oldName, newEntity.getName());

        final GenreRs cmpEntity = service.get(3);
        Assertions.assertEquals(newEntity.getId(), cmpEntity.getId());
        Assertions.assertEquals(newEntity.getName(), cmpEntity.getName());
    }

    @Test
    @Order(3)
    void deleteTest() {
        service.delete(3);
        Assertions.assertEquals(2, service.getAll().size());

        final GenreRs last = service.get(2);
        Assertions.assertEquals(2, last.getId());

        final GenreRs newEntity = service.create(mapper.toRqDto("Bay"));
        Assertions.assertEquals(3, service.getAll().size());
        Assertions.assertEquals(4, newEntity.getId());
    }
}
