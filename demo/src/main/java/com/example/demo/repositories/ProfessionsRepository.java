package com.example.demo.repositories;

import com.example.demo.entities.Profession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfessionsRepository extends JpaRepository<Profession, Long> {
    boolean existsByName(String name);

    Optional<Profession> findByName(String name);
}
