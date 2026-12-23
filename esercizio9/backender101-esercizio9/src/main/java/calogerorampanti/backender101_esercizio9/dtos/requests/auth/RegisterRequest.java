package calogerorampanti.backender101_esercizio9.dtos.requests.auth;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record RegisterRequest(

        @NotBlank(message = "username is mandatory")
        String username,

        @NotBlank(message = "password is mandatory")
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[\\W_])\\S{8,}$",
                message = "The password must be at least 8 characters long and include 1 lowercase letter, 1 uppercase letter, 1 number, and 1 special character, with no spaces."
        )
        String password,

        @NotBlank(message = "firstName must contain at least one non white space character")
        String firstName,

        @NotBlank(message = "lastName must contain at least one non white space character")
        String lastName,

        @NotNull
        @Min(value = 18, message = "You must be of legal age")
        Integer age,

        @NotBlank(message = "taxId is mandatory")
        @Pattern(
                regexp = "^[A-Z]{6}[0-9]{2}[A-EHLMPR-T][0-9]{2}[A-Z][0-9]{3}[A-Z]$",
                message = "taxId is not valid. Insert a valid taxId"
        )
        String taxId
) {}
