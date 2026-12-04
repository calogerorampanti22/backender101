package com.example.demo.repositories;

import com.example.demo.entities.Profession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessionsRepository extends JpaRepository<Profession, Long> {
    boolean existsByName(String name);
}
