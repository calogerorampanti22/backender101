package com.example.demo.controllers;


import com.example.demo.entities.Person;
import com.example.demo.services.PeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonController {

    @Autowired
    private PeopleService peopleService;

    @PostMapping("/create")
    public Person createPerson(@RequestBody Person person) {
        return peopleService.addNewPerson(person);
    }

    @GetMapping("/readAll")
    public List<Person> readAllPeople() {
        return peopleService.getAllPeople();
    }

    @PutMapping("/update")
    public Person updatePerson(@RequestBody Person person) {
        return peopleService.updatePerson(person);
    }

    @DeleteMapping("{id}/delete")
    public void deletePerson(@PathVariable Long id) {
        peopleService.deletePerson(id);
    }
}

