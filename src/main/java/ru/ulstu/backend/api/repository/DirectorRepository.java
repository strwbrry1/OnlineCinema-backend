package ru.ulstu.backend.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ru.ulstu.backend.api.entity.Director;

@Repository
public interface DirectorRepository extends JpaRepository<Director, Integer> {

}
