package com.example.demo.controllers.Person.responses;

public record ReadAllPeopleResponse(
    String firstName,
    String lastName,
    Integer age,
    String professionName
) {}
