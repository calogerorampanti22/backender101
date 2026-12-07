package com.example.demo.daos;

import com.example.demo.entities.Profession;

import java.util.List;
import java.util.Optional;

public interface ProfessionDao {
    Profession createProfession(Profession profession);
    List<Profession> findAllProfessions();
    Profession updateProfession(Profession profession);
    void deleteProfessionById(Long professionId);

    boolean existsByName(String name);

    Optional<Profession> findById(Long id);
    Optional<Profession> findByName(String name);
}
