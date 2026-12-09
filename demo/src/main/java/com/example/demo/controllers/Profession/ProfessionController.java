package com.example.demo.controllers.Profession;

import com.example.demo.controllers.Profession.requests.ProfessionRequest;
import com.example.demo.controllers.Profession.responses.ProfessionResponse;
import com.example.demo.services.PeopleService;
import com.example.demo.services.ProfessionsService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professions")
public class ProfessionController {
    @Autowired
    private ProfessionsService professionsService;

    @Autowired
    private PeopleService peopleService;

    @PostMapping("/create")
    public ResponseEntity<ProfessionResponse> createProfession(@Valid @RequestBody ProfessionRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(professionsService.addNewProfession(request));
    }

    @GetMapping("/readAll")
    public ResponseEntity<List<ProfessionResponse>> readAllProfessions() {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(professionsService.getAllProfessions());
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<ProfessionResponse> updateProfession(@PathVariable @Positive(message = "Id must be positive") Long id, @Valid @RequestBody ProfessionRequest request) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(professionsService.updateProfession(id, request));
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Void> deleteProfession(@PathVariable @Positive(message = "Id must be positive") Long id) {

        professionsService.deleteProfession(id);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

    @GetMapping("/profession")
    public ResponseEntity<List<ProfessionResponse>> getProfessionByPerson(@NotBlank(message = "First name must contain at least 1 character") @RequestParam String firstName,
                                                                          @NotBlank(message = "Last name must contain at least 1 character") @RequestParam String lastName) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(peopleService.getProfessionByPersonFirstNameAndLastName(firstName, lastName));
    }
}
