package com.example.demo.services;

import com.example.demo.daos.PersonDao;
import com.example.demo.entities.Person;
import com.example.demo.repositories.PeopleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PeopleService {
    @Autowired
    private PersonDao personDao;

    public Person addNewPerson(Person person) {
        return personDao.createPerson(person);
    }

    public List<Person> getAllPeople() {
        return personDao.findAllPeople();
    }

    public Person updatePerson(Person person) {
        Optional<Person> personToUpdate = personDao.findPersonById(person.getId());

        if (personToUpdate.isEmpty()) {
            return null;
        }

        if(person.getFirstName() != null && !person.getFirstName().isBlank()) personToUpdate.get().setFirstName(person.getFirstName());
        if(person.getLastName() != null && !person.getLastName().isBlank()) personToUpdate.get().setLastName(person.getLastName());
        if(person.getAge() != null) personToUpdate.get().setAge(person.getAge());

        return personDao.updatePerson(personToUpdate.get());
    }

    public void deletePerson(Long personId) {
    if(!personDao.existsPersonById(personId)) {
        return;
    }

        personDao.deletePersonById(personId);
    }
}
