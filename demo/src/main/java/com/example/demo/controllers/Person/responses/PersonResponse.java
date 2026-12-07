package com.example.demo.controllers.Person.responses;

import com.example.demo.controllers.Profession.responses.ProfessionResponse;

public record PersonResponse(
        String firstName,
        String lastName,
        Integer age,
        ProfessionResponse profession
) {}
