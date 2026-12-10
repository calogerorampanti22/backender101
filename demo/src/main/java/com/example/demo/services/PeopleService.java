package com.example.demo.services;

import com.example.demo.controllers.Person.requests.PersonRequest;
import com.example.demo.controllers.Person.responses.GetNamesByCharResponse;
import com.example.demo.controllers.Person.responses.PersonResponse;
import com.example.demo.controllers.Profession.responses.ProfessionResponse;
import com.example.demo.controllers.exceptions.PersonNotFoundException;
import com.example.demo.controllers.exceptions.ProfessionNotFoundException;
import com.example.demo.daos.PersonDao;
import com.example.demo.daos.ProfessionDao;
import com.example.demo.entities.Person;
import com.example.demo.entities.Profession;
import com.example.demo.mappers.PersonMapper;
import com.example.demo.mappers.ProfessionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.*;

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

        // Controllo se esiste nel database una profession con l'id contenuto nella request
        Optional<Profession> personProfession = professionDao.findById(person.getProfessionId());
        if (personProfession.isEmpty()) {
            throw new ProfessionNotFoundException("The profession with id " +  person.getProfessionId() + " was not found");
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

        Optional<Profession> personProfession = professionDao.findById(personToUpdate.getProfessionId());
        if (personProfession.isEmpty()) {
            throw new ProfessionNotFoundException("The profession with id " +  personToUpdate.getProfessionId() + " was not found");
        }

        if(StringUtils.hasText(personToUpdate.getFirstName())) person.get().setFirstName(personToUpdate.getFirstName());
        if(StringUtils.hasText(personToUpdate.getLastName())) person.get().setLastName(personToUpdate.getLastName());
        if(personToUpdate.getAge() != null) person.get().setAge(personToUpdate.getAge());
        if(personToUpdate.getProfessionId() != null) person.get().setProfessionId(personToUpdate.getProfessionId());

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

        List<Profession> professions = peopleToFind.stream()
                .map(Person::getProfessionId) // Trasformo lo stream da stream di Person a stream di Long
                .filter(Objects::nonNull) // Filtro gli elementi non nulli
                .map(professionId -> professionDao.findById(professionId)) // Trasformo i professionId della tabella people in profession
                .flatMap(Optional::stream) // Rimuovo eventuali oggetti optional empty
                .toList(); // Conservo nella lista

        return professionMapper.toDto(professions);
    }

    public GetNamesByCharResponse getNamesByChar(String initial) {
        StringBuilder output = new StringBuilder();

        List<Person> people = personDao.findAllPeopleStartingWithIgnoreCase(initial);

        if(people.isEmpty()) {
            return new GetNamesByCharResponse("");
        }

        for(Person person : people) {
            output.append(person.getFirstName()).append(", ");
        }

        output = new StringBuilder(output.substring(0, output.length() - 2));
        return new GetNamesByCharResponse(output.toString());
    }
}
