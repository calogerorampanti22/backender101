package com.example.demo.services;

import com.example.demo.controllers.Person.requests.PersonRequest;
import com.example.demo.controllers.Person.responses.PersonResponse;
import com.example.demo.controllers.Profession.requests.ProfessionRequest;
import com.example.demo.controllers.Profession.responses.ProfessionResponse;
import com.example.demo.daos.PersonDao;
import com.example.demo.entities.Person;
import com.example.demo.entities.Profession;
import com.example.demo.mappers.PersonMapper;
import com.example.demo.mappers.ProfessionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PeopleService {
    @Autowired
    private PersonDao personDao;
    @Autowired
    private PersonMapper personMapper;
    @Autowired
    private ProfessionsService professionService;
    @Autowired
    private ProfessionMapper professionMapper;

    public PersonResponse addNewPerson(PersonRequest request) {
        // Converto da DTO a Entity
        Person person = personMapper.toEntity(request);

        // Controllo se è presente un lavoro nella request
        if(person.getProfession() != null) { // Se è presente nella request
            professionService.addNewProfession(person.getProfession()); // Questo metodo controlla internamente se il lavoro esiste già
        }

        return personMapper.toDTO(personDao.createPerson(person));
    }

    public List<PersonResponse> getAllPeople() {
        return personMapper.toDTO(personDao.findAllPeople());
    }

    public PersonResponse updatePerson(Long id, PersonRequest request) {

        // Controllo se la persona esiste nel database
        Optional<Person> person = personDao.findPersonById(id);
        if(person.isEmpty()) {
            return null;
        }

        // Converto da DTO a Entity
        Person personToUpdate = personMapper.toEntity(request);

        // Controllo se è presente un lavoro nella request
        if(personToUpdate.getProfession() != null) { // Se è presente nella request
            professionService.addNewProfession(personToUpdate.getProfession()); // Questo metodo controlla internamente se il lavoro esiste già
        }

        if(StringUtils.hasText(personToUpdate.getFirstName())) person.get().setFirstName(personToUpdate.getFirstName());
        if(StringUtils.hasText(personToUpdate.getLastName())) person.get().setLastName(personToUpdate.getLastName());
        if(personToUpdate.getAge() != null) person.get().setAge(personToUpdate.getAge());
        if(personToUpdate.getProfession() != null) person.get().setProfession(personToUpdate.getProfession());

        return personMapper.toDTO(personDao.updatePerson(person.get()));
    }

    public void deletePerson(Long personId) {
    if(!personDao.existsPersonById(personId)) {
        return;
    }

        personDao.deletePersonById(personId);
    }

    public List<ProfessionResponse> getProfessionByPersonFirstNameAndLastName(String firstName, String lastName) {
        List<Person> peopleToFind = personDao.findPeopleByNames(firstName, lastName);
        if(peopleToFind.isEmpty()) {
            return null;
        }
        List<Profession> professions = new ArrayList<>();
        for(Person person : peopleToFind) {
            professions.add(person.getProfession());
        }
        return professionMapper.toDto(professions);
    }
}
