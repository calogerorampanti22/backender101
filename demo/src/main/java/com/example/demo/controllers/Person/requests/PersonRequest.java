package com.example.demo.controllers.Person.requests;

import com.example.demo.controllers.Profession.requests.ProfessionRequest;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record PersonRequest(
        @NotBlank(message = "First name cannot be empty")
        String firstName,

        @NotBlank(message = "Last name cannot be empty")
        String lastName,

        @Min(value = 0, message = "L'età deve essere positiva")
        Integer age,

        ProfessionRequest profession
) {
}
