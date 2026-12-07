package com.example.demo.controllers.Profession;

import com.example.demo.controllers.Profession.requests.ProfessionRequest;
import com.example.demo.controllers.Profession.responses.ProfessionResponse;
import com.example.demo.entities.Profession;
import com.example.demo.services.PeopleService;
import com.example.demo.services.ProfessionsService;
import org.springframework.beans.factory.annotation.Autowired;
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
    public ProfessionResponse createProfession(@RequestBody ProfessionRequest request) {
        return professionsService.addNewProfession(request);
    }

    @GetMapping("/readAll")
    public List<ProfessionResponse> readAllProfessions() {
        return professionsService.getAllProfessions();
    }

    @PutMapping("/{id}/update")
    public ProfessionResponse updateProfession(@PathVariable Long id, @RequestBody ProfessionRequest request) {
        return professionsService.updateProfession(id, request);
    }

    @DeleteMapping("/{id}/delete")
    public void deleteProfession(@PathVariable Long id) {
        professionsService.deleteProfession(id);
    }

    @GetMapping("/profession")
    public List<ProfessionResponse> getProfessionByPerson(@RequestParam String firstName, @RequestParam String lastName) {
        return peopleService.getProfessionByPersonFirstNameAndLastName(firstName, lastName);
    }
}
