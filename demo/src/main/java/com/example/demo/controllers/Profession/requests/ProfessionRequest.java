package com.example.demo.controllers.Profession.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ProfessionRequest(

        @NotBlank(message = "Profession name must be not null")
        String name,

        @Positive(message = "Profession id must be positive")
        Long professionId
) {
}
