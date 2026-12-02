package com.example.demo.services;

import com.example.demo.entities.Person;
import com.example.demo.repositories.PeopleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PeopleService {
    @Autowired
    private PeopleRepository peopleRepository;

    public Person addNewPerson(Person person) {
        return peopleRepository.save(person);
    }

    public List<Person> getAllPeople() {
        return peopleRepository.findAll();
    }

    public void deletePerson(Person person) {
        if(!peopleRepository.existsById(person.getId())) {
            return;
        }

        peopleRepository.delete(person);
    }
}
