package calogerorampanti.backender101_esercizio9.dtos.requests.auth;

import jakarta.validation.constraints.NotNull;

public record LoginRequest(

        @NotNull(message = "username must not be empty")
        String username,

        @NotNull(message = "password must not be empty")
        String password
) {
}
