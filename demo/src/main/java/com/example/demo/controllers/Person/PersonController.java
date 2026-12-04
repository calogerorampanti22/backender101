package com.example.demo.controllers.Person;


import com.example.demo.controllers.Person.requests.CreatePersonRequest;
import com.example.demo.controllers.Person.responses.CreatePersonResponse;
import com.example.demo.controllers.Person.responses.ReadAllPeopleResponse;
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
    public CreatePersonResponse createPerson(@RequestBody CreatePersonRequest request) {
        return peopleService.addNewPerson(request);
    }

    @GetMapping("/readAll")
    public List<ReadAllPeopleResponse> readAllPeople() {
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

