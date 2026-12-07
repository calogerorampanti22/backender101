package com.example.demo.controllers.Profession;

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
    public Profession createProfession(@RequestBody Profession profession) {
        return professionsService.addNewProfession(profession);
    }

    @GetMapping("/readAll")
    public List<Profession> readAllProfessions() {
        return professionsService.getAllProfessions();
    }

    @PutMapping("/update")
    public Profession updateProfession(@RequestBody Profession profession) {
        return professionsService.updateProfession(profession);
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
