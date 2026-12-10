package com.example.demo.controllers.Person.requests;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record PersonRequest(
                @NotBlank(message = "First name cannot be empty") String firstName,

                @NotBlank(message = "Last name cannot be empty") String lastName,

                @Min(value = 0, message = "Age must be positive") Integer age,

                @Positive(message = "professionId must be positive") Long professionId) {
}
