package com.example.demo.services;

import com.example.demo.controllers.Person.requests.PersonRequest;
import com.example.demo.controllers.Person.responses.GetNamesByCharResponse;
import com.example.demo.controllers.Person.responses.PersonResponse;
import com.example.demo.controllers.Profession.responses.ProfessionResponse;
import com.example.demo.controllers.exceptions.IllegalInitialException;
import com.example.demo.controllers.exceptions.PersonNotFoundException;
import com.example.demo.daos.PersonDao;
import com.example.demo.daos.ProfessionDao;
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
    private ProfessionDao professionDao;
    @Autowired
    private ProfessionMapper professionMapper;

    public PersonResponse addNewPerson(PersonRequest request) {
        // Converto da DTO a Entity
        Person person = personMapper.toEntity(request);

        // Controllo se è presente un lavoro nella request
        if(person.getProfession() != null) { // Se è presente nella request
            // Controllo se il lavoro è presente nel database
            Optional<Profession> profession = professionDao.findByName(person.getProfession().getName());
            if(profession.isEmpty()) { // Se non è presente lo aggiungo
                Profession created = professionDao.createProfession(person.getProfession());
                person.setProfession(created);
            } else {
                person.setProfession(profession.get());
            }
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
            throw new PersonNotFoundException("La persona con id " + id + " non esiste");
        }

        // Converto da DTO a Entity
        Person personToUpdate = personMapper.toEntity(request);

        // Controllo se è presente un lavoro nella request
        if(personToUpdate.getProfession() != null) { // Se è presente nella request
            // Controllo se il lavoro è presente nel database
            Optional<Profession> profession = professionDao.findByName(personToUpdate.getProfession().getName());
            if(profession.isEmpty()) { // Se non è presente, lo creo
                Profession created = professionDao.createProfession(personToUpdate.getProfession());
                person.get().setProfession(created);
            } else {
                person.get().setProfession(profession.get());
            }
        }

        if(StringUtils.hasText(personToUpdate.getFirstName())) person.get().setFirstName(personToUpdate.getFirstName());
        if(StringUtils.hasText(personToUpdate.getLastName())) person.get().setLastName(personToUpdate.getLastName());
        if(personToUpdate.getAge() != null) person.get().setAge(personToUpdate.getAge());


        return personMapper.toDTO(personDao.updatePerson(person.get()));
    }

    public void deletePerson(Long personId) {
    if(!personDao.existsPersonById(personId)) {
        throw new PersonNotFoundException("La persona con id " + personId + " non esiste");
    }
        personDao.deletePersonById(personId);
    }

    public List<ProfessionResponse> getProfessionByPersonFirstNameAndLastName(String firstName, String lastName) {
        List<Person> peopleToFind = personDao.findPeopleByNames(firstName, lastName);
        if(peopleToFind.isEmpty()) {
            throw new PersonNotFoundException("La persona " + firstName + " " + lastName + " non esiste");
        }
        List<Profession> professions = new ArrayList<>();
        for(Person person : peopleToFind) {
            professions.add(person.getProfession());
        }
        return professionMapper.toDto(professions);
    }

    public GetNamesByCharResponse getNamesByChar(char initial) {
        StringBuilder output = new StringBuilder();

        if(!isInputValid(initial)) {
            throw new IllegalInitialException("Invalid input");
        }

        List<Person> people = personDao.findAllPeopleStartingWithIgnoreCase(String.valueOf(initial));

        if(people.isEmpty()) {
            return new GetNamesByCharResponse("");
        }

        for(Person person : people) {
            output.append(person.getFirstName()).append(", ");
        }

        output = new StringBuilder(output.substring(0, output.length() - 2));
        return new GetNamesByCharResponse(output.toString());
    }

    private boolean isInputValid(char input) {
        // Verifico che l'input non sia null, non sia una stringa vuota e che abbia lunghezza 1
        return Character.isLetter(input);
    }
}
