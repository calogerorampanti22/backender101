package com.example.demo.controllers.Person;


import com.example.demo.controllers.Person.requests.PersonRequest;
import com.example.demo.controllers.Person.responses.GetNamesByCharResponse;
import com.example.demo.controllers.Person.responses.PersonResponse;
import com.example.demo.services.PeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonController {

    @Autowired
    private PeopleService peopleService;

    @PostMapping("/create")
    public PersonResponse createPerson(@RequestBody PersonRequest request) {
        return peopleService.addNewPerson(request);
    }

    @GetMapping("/readAll")
    public List<PersonResponse> readAllPeople() {
        return peopleService.getAllPeople();
    }

    @PutMapping("/{id}/update")
    public PersonResponse updatePerson(@PathVariable Long id, @RequestBody PersonRequest request) {
        return peopleService.updatePerson(id, request);
    }

    @DeleteMapping("/{id}/delete")
    public void deletePerson(@PathVariable Long id) {
        peopleService.deletePerson(id);
    }

    @GetMapping
    public ResponseEntity<GetNamesByCharResponse> getNamesByChar(@RequestParam char initial) {
        if(peopleService.getNamesByChar(initial).output().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(peopleService.getNamesByChar(initial));
    }
}

