package com.example.demo.controllers.Person.responses;

public record PersonResponse(
                String firstName,
                String lastName,
                Integer age,
                Long professionId) {
}
