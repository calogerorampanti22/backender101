package com.example.demo.controllers.Person.requests;

public record CreatePersonRequest(
        String firstName,
        String lastName,
        Integer age,
        Long professionId
) {
}
