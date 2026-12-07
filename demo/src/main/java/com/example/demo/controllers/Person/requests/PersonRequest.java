package com.example.demo.controllers.Person.requests;

import com.example.demo.controllers.Profession.requests.ProfessionRequest;

public record PersonRequest(
        String firstName,
        String lastName,
        Integer age,
        ProfessionRequest profession
) {
}
