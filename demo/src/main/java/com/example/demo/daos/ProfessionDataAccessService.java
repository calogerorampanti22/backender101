package com.example.demo.daos;

import com.example.demo.entities.Profession;
import com.example.demo.repositories.ProfessionsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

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
    public Profession updateProfession(Profession profession) {
        return professionsRepository.save(profession);
    }

    @Override
    public void deleteProfessionById(Long professionId) {
        professionsRepository.deleteById(professionId);
    }

    @Override
    public boolean existsByName(String name) {
        return professionsRepository.existsByName(name);
    }

    @Override
    public Optional<Profession> findById(Long id) {
        return professionsRepository.findById(id);
    }

    @Override
    public Optional<Profession> findByName(String name) {
        return professionsRepository.findByName(name);
    }
}
