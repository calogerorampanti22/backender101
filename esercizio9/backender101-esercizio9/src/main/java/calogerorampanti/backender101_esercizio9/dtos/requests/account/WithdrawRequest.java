package calogerorampanti.backender101_esercizio9.dtos.requests.account;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record WithdrawRequest(
        @NotNull(message = "customerId field is mandatory")
        UUID accountId,

        @NotNull(message = "amount field is mandatory")
        @DecimalMin(value = "0.01", message = "The minimum withdraw amount is € 0.01")
        @DecimalMax(value = "1000000000.00", message = "The maximum withdraw amount is € 1.000.000.000,00 for single transaction")
        @Digits(integer = 10, fraction = 2, message = "You must insert 10 integer digits and 2 decimal digits")
        BigDecimal amount
) {
}
