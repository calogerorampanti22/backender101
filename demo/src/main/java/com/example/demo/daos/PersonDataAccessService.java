package com.example.demo.daos;

import com.example.demo.entities.Person;
import com.example.demo.repositories.PeopleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PersonDataAccessService implements PersonDao {

    @Autowired
    private PeopleRepository peopleRepository;

    @Override
    public Person createPerson(Person person) {
        return peopleRepository.save(person);
    }

    @Override
    public List<Person> findAllPeople() {
        return peopleRepository.findAll();
    }

    @Override
    public Person updatePerson(Person person) {
        return peopleRepository.save(person);
    }

    @Override
    public void deletePersonById(Long personId) {
        peopleRepository.deleteById(personId);
    }

    @Override
    public Optional<Person> findPersonById(Long id) {
        return peopleRepository.findById(id);
    }

    @Override
    public boolean existsPersonById(Long id) {
        return peopleRepository.existsById(id);
    }

    @Override
    public Optional<Person> findPersonByNames(String firstName, String lastName) {
        return peopleRepository.findByFirstNameAndLastName(firstName, lastName);
    }

    @Override
    public List<Person> findPeopleByNames(String firstName, String lastName) {
        return peopleRepository.findAllByFirstNameAndLastName(firstName, lastName);
    }

    @Override
    public List<Person> findPeopleByProfessionId(Long professionId) {
        return peopleRepository.findAllByProfessionId(professionId);
    }
}
