package com.example.demo.daos;

import com.example.demo.entities.Profession;

import java.util.List;

public interface ProfessionDao {
    Profession createProfession(Profession profession);
    List<Profession> findAllProfessions();

    boolean existsByName(String name);
}
