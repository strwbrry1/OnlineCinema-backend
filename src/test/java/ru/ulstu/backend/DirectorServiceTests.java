package ru.ulstu.backend;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import ru.ulstu.backend.api.entity.response.DirectorRs;
import ru.ulstu.backend.api.exception.NotFoundException;
import ru.ulstu.backend.api.mapper.DirectorMapper;
import ru.ulstu.backend.api.service.DirectorService;

@SpringBootTest
@TestMethodOrder(OrderAnnotation.class)
public class DirectorServiceTests {
    @Autowired
    private DirectorService service;
    @Autowired
    private DirectorMapper mapper;

    @Test
    void getTest() {
        Assertions.assertThrows(NotFoundException.class, () -> service.get(0));
    }

    @Test
    @Order(1)
    void createTest() {
        service.create(mapper.toRqDto("Ridley"));
        service.create(mapper.toRqDto("Nolan"));
        final DirectorRs last = service.create(mapper.toRqDto("Balabanov"));

        Assertions.assertEquals(3, service.getAll().size());

        final DirectorRs cmpEntity = service.get(3);
        Assertions.assertEquals(last.getId(), cmpEntity.getId());
        Assertions.assertEquals(last.getName(), cmpEntity.getName());
    }

    @Test
    @Order(2)
    void updateTest() {
        final String test = "TEST";
        final DirectorRs entity = service.get(3);
        final String oldName = entity.getName();
        final DirectorRs newEntity = service.update(3, mapper.toRqDto(test));

        Assertions.assertEquals(3, service.getAll().size());
        Assertions.assertEquals(test, newEntity.getName());
        Assertions.assertNotEquals(oldName, newEntity.getName());

        final DirectorRs cmpEntity = service.get(3);
        Assertions.assertEquals(newEntity.getId(), cmpEntity.getId());
        Assertions.assertEquals(newEntity.getName(), cmpEntity.getName());
    }

    @Test
    @Order(3)
    void deleteTest() {
        service.delete(3);
        Assertions.assertEquals(2, service.getAll().size());

        final DirectorRs last = service.get(2);
        Assertions.assertEquals(2, last.getId());

        final DirectorRs newEntity = service.create(mapper.toRqDto("Bay"));
        Assertions.assertEquals(3, service.getAll().size());
        Assertions.assertEquals(4, newEntity.getId());
    }
}
