package calogerorampanti.backender101_esercizio9.mappers;

import calogerorampanti.backender101_esercizio9.dtos.requests.auth.RegisterRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.customer.GetCustomerInfoResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Customer;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    // RegisterRequest
    Customer toCustomer(RegisterRequest request);

    // GetCustomerInfoReponse
    GetCustomerInfoResponse customerToGetCustomerInfoResponse(Customer customer, List<Account> relatedAccounts);
}
