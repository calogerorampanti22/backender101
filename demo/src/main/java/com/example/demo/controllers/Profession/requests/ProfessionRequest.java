package com.example.demo.controllers.Profession.requests;

import jakarta.validation.constraints.NotBlank;

public record ProfessionRequest(

        @NotBlank(message = "Profession name must be not null")
        String name
) {
}
