package com.example.demo.controllers.Person;


import com.example.demo.controllers.Person.requests.PersonRequest;
import com.example.demo.controllers.Person.responses.GetNamesByCharResponse;
import com.example.demo.controllers.Person.responses.PersonResponse;
import com.example.demo.services.PeopleService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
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
    public ResponseEntity<PersonResponse> createPerson(@Valid @RequestBody PersonRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(peopleService.addNewPerson(request));
    }

    @GetMapping("/readAll")
    public ResponseEntity<List<PersonResponse>> readAllPeople() {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(peopleService.getAllPeople());

    }

    @PutMapping("/{id}/update")
    public ResponseEntity<PersonResponse> updatePerson(@PathVariable @Positive(message = "Id must be positive") Long id, @Valid @RequestBody PersonRequest request) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(peopleService.updatePerson(id, request));
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Void> deletePerson(@PathVariable @Positive(message = "Id must be positive") Long id) {

        peopleService.deletePerson(id);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

    @GetMapping
    public ResponseEntity<GetNamesByCharResponse> getNamesByChar(@RequestParam
                                                                 @NotBlank(message = "Initial must not be empty")
                                                                 @Pattern(regexp = "^[a-zA-Z]$", message = "Initial must be a single letter")
                                                                 String initial) {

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

