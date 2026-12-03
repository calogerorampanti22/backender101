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

        personToUpdate.get().setFirstName(person.getFirstName());
        personToUpdate.get().setLastName(person.getLastName());
        personToUpdate.get().setAge(person.getAge());

        return personDao.updatePerson(personToUpdate.get());
    }

    public void deletePerson(Person person) {
        Optional<Person> personToDelete = personDao.findPersonById(person.getId());
        if(personToDelete.isEmpty()) {
            return;
        }

        personDao.deletePerson(person);
    }
}
