package com.example.demo.controllers.Person.responses;

public record CreatePersonResponse(
        String firstName,
        String lastName,
        Integer age,
        String professionName
) {}
