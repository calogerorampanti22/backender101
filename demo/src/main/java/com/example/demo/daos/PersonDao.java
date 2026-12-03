package com.example.demo.daos;

import com.example.demo.entities.Person;

import java.util.List;
import java.util.Optional;

public interface PersonDao {
    Person createPerson(Person person);
    List<Person> findAllPeople();
    Person updatePerson(Person person);
    void deletePerson(Person person);

    Optional<Person> findPersonById(Long id);
}
