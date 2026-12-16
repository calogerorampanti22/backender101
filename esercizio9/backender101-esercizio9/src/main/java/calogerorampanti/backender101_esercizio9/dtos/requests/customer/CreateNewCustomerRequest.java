package calogerorampanti.backender101_esercizio9.dtos.requests.customer;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CreateNewCustomerRequest(

        @NotBlank(message = "firstName must contain at least one non white space character")
        String firstName,

        @NotBlank(message = "lastName must contain at least one non white space character")
        String lastName,

        @Min(value = 18, message = "You must be of legal age")
        Integer age,

        @NotBlank(message = "taxId is mandatory")
        @Pattern(
                regexp = "^[A-Z]{6}[0-9]{2}[A-EHLMPR-T][0-9]{2}[A-Z][0-9]{3}[A-Z]$",
                message = "taxId is not valid. Insert a valid taxId"
        )
        String taxId
) {
}
