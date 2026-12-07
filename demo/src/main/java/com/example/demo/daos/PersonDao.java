package com.example.demo.daos;

import com.example.demo.entities.Person;

import java.util.List;
import java.util.Optional;

public interface PersonDao {
    Person createPerson(Person person);
    List<Person> findAllPeople();
    Person updatePerson(Person person);
    void deletePersonById(Long personId);

    Optional<Person> findPersonById(Long id);
    boolean existsPersonById(Long id);

    List<Person> findPeopleByNames(String firstName, String lastName);

    List<Person> findPeopleByProfessionId(Long professionId);

    List<Person> findAllPeopleStartingWithIgnoreCase(String name);
}
