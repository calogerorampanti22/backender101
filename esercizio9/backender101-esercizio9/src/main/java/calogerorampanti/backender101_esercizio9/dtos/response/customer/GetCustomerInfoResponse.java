package calogerorampanti.backender101_esercizio9.dtos.response.customer;

import java.time.LocalDateTime;
import java.util.List;

public record GetCustomerInfoResponse(
        String firstName,
        String lastName,
        Integer age,
        String taxId,
        LocalDateTime createdAt,
        List<AccountDetailsResponse> relatedAccounts
) {
}
