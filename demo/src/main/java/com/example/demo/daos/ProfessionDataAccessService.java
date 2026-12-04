package com.example.demo.daos;

import com.example.demo.entities.Profession;
import com.example.demo.repositories.ProfessionsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProfessionDataAccessService implements ProfessionDao {
    @Autowired
    private ProfessionsRepository professionsRepository;

    @Override
    public Profession createProfession(Profession profession) {
        return professionsRepository.save(profession);
    }

    @Override
    public List<Profession> findAllProfessions() {
        return professionsRepository.findAll();
    }

    @Override
    public boolean existsByName(String name) {
        return professionsRepository.existsByName(name);
    }
}
