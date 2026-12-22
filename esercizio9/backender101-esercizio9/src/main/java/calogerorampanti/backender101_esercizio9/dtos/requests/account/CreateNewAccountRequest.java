package calogerorampanti.backender101_esercizio9.dtos.requests.account;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateNewAccountRequest(
        @NotNull(message = "customerId field is mandatory")
        UUID customerId
) {
}
