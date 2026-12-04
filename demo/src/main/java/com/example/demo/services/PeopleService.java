package com.example.demo.services;

import com.example.demo.controllers.Person.requests.CreatePersonRequest;
import com.example.demo.controllers.Person.responses.CreatePersonResponse;
import com.example.demo.controllers.Person.responses.ReadAllPeopleResponse;
import com.example.demo.daos.PersonDao;
import com.example.demo.daos.ProfessionDao;
import com.example.demo.entities.Person;
import com.example.demo.entities.Profession;
import com.example.demo.mappers.PersonMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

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

    public CreatePersonResponse addNewPerson(CreatePersonRequest request) {

        // Controllo se esiste una professione con l'id passato nella request
        Optional<Profession> profession = professionDao.findById(request.professionId());
        if(profession.isEmpty()) {
            return null;
        }
         // Conversione da DTO a Entity
        Person person = personMapper.toEntity(request, profession.get());

        return personMapper.toDTO(personDao.createPerson(person));
    }

    public List<ReadAllPeopleResponse> getAllPeople() {
        return personMapper.toDTO(personDao.findAllPeople());
    }

    public Person updatePerson(Person person) {
        Optional<Person> personToUpdate = personDao.findPersonById(person.getId());

        if (personToUpdate.isEmpty()) {
            return null;
        }

        if(StringUtils.hasText(person.getFirstName())) personToUpdate.get().setFirstName(person.getFirstName());
        if(StringUtils.hasText(person.getLastName())) personToUpdate.get().setLastName(person.getLastName());
        if(person.getAge() != null) personToUpdate.get().setAge(person.getAge());

        return personDao.updatePerson(personToUpdate.get());
    }

    public void deletePerson(Long personId) {
    if(!personDao.existsPersonById(personId)) {
        return;
    }

        personDao.deletePersonById(personId);
    }

    public Profession getProfessionByPersonFirstNameAndLastName(String firstName, String lastName) {
        Optional<Person> personToFind = personDao.findPersonByNames(firstName, lastName);
        return personToFind.map(Person::getProfession).orElse(null);

    }
}
