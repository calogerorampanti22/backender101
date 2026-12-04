package com.example.demo.services;

import com.example.demo.daos.PersonDao;
import com.example.demo.daos.ProfessionDao;
import com.example.demo.entities.Person;
import com.example.demo.entities.Profession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;

@Service
public class ProfessionsService {
    @Autowired
    private ProfessionDao professionDao;

    @Autowired
    private PersonDao personDao;

    public Profession addNewProfession(Profession profession) {

        // Controllo se esiste già una professione con lo stesso nome
        if(professionDao.existsByName(profession.getName())) { // Se esiste già ritorno null
            return null;
        }

        return professionDao.createProfession(profession);
    }

    public List<Profession> getAllProfessions() {
        return professionDao.findAllProfessions();
    }

    public Profession updateProfession(Profession profession) {
        Optional<Profession> professionToUpdate = professionDao.findById(profession.getId());

        if(professionToUpdate.isEmpty()) {
            return null;
        }

        if(StringUtils.hasText(professionToUpdate.get().getName())) {
            professionToUpdate.get().setName(profession.getName());
        }

        return professionDao.updateProfession(professionToUpdate.get());
    }

    public void deleteProfession(Long professionId) {
        // Controllo se la professione non esiste
        if(professionDao.findById(professionId).isEmpty()) {
            return;
        }

        // Lista di persone che svolgono la professione da eliminare
        List<Person> people = personDao.findPeopleByProfessionId(professionId);
        // Setto a null la professione di quelle persone
        for(Person person : people) {
            person.setProfession(null);
        }

        professionDao.deleteProfessionById(professionId);
    }
}
