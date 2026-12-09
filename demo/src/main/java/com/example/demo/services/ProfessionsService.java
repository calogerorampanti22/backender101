package com.example.demo.services;

import com.example.demo.controllers.Profession.requests.ProfessionRequest;
import com.example.demo.controllers.Profession.responses.ProfessionResponse;
import com.example.demo.controllers.exceptions.IllegalProfessionException;
import com.example.demo.controllers.exceptions.ProfessionAlreadyExistsException;
import com.example.demo.controllers.exceptions.ProfessionNotFoundException;
import com.example.demo.daos.PersonDao;
import com.example.demo.daos.ProfessionDao;
import com.example.demo.entities.Person;
import com.example.demo.entities.Profession;
import com.example.demo.mappers.ProfessionMapper;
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
    private ProfessionMapper professionMapper;
    @Autowired
    private PersonDao personDao;

    public ProfessionResponse addNewProfession(ProfessionRequest request) {

        // Converto in Entity
        Profession professionToAdd = professionMapper.toEntity(request);

        if(!StringUtils.hasText(professionToAdd.getName())) {
            throw new IllegalProfessionException("La professione deve avere un nome");
        }

        // Controllo se esiste già una professione con lo stesso nome
        if(professionDao.existsByName(professionToAdd.getName())) {
            throw new ProfessionAlreadyExistsException("La professione " + professionToAdd.getName() + " esiste già");
        }

        return professionMapper.toDto(professionDao.createProfession(professionToAdd));
    }

    public List<ProfessionResponse> getAllProfessions() {
        return professionMapper.toDto(professionDao.findAllProfessions());
    }

    public ProfessionResponse updateProfession(Long id, ProfessionRequest request) {

        // Verifico se esiste una professione con quell'id
        Optional<Profession> profession = professionDao.findById(id);
        if(profession.isEmpty()) {
            throw new ProfessionNotFoundException("La professione con id " + id + " non esiste");
        }

        // Converto in Entity
        Profession professionToUpdate = professionMapper.toEntity(request);

        if(StringUtils.hasText(professionToUpdate.getName())) {
            profession.get().setName(professionToUpdate.getName());
        }

        return professionMapper.toDto(professionDao.updateProfession(profession.get()));
    }

    public void deleteProfession(Long professionId) {
        // Controllo se la professione non esiste
        if(professionDao.findById(professionId).isEmpty()) {
            throw new ProfessionNotFoundException("La professione con id " + professionId + " non esiste");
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
