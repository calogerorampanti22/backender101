package com.example.demo.services;

import com.example.demo.daos.ProfessionDao;
import com.example.demo.entities.Profession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessionsService {
    @Autowired
    private ProfessionDao professionDao;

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
}
