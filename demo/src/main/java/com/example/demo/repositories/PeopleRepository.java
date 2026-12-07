package com.example.demo.repositories;

import com.example.demo.entities.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeopleRepository extends JpaRepository<Person, Long> {
    List<Person> findAllByFirstNameAndLastName(String firstName, String lastName);

    List<Person> findAllByProfessionId(Long professionId);

    List<Person> findByFirstNameStartingWithIgnoreCase(String name);
}
