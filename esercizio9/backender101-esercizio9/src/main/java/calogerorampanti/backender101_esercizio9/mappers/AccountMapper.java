package calogerorampanti.backender101_esercizio9.mappers;

import calogerorampanti.backender101_esercizio9.dtos.requests.account.CreateNewAccountRequest;
import calogerorampanti.backender101_esercizio9.dtos.requests.account.CreateNewAccountResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.GetAccountBalanceResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    // CreateNewAccountRequest
    Account toEntity(CreateNewAccountRequest createNewAccountRequest);

    // CreateNewAccountResponse
    @Mapping(source = "customer.firstName", target = "customerFirstName")
    @Mapping(source = "customer.lastName", target = "customerLastName")
    @Mapping(source = "account.createdAt", target = "createdAt")
    CreateNewAccountResponse toCreateNewAccountResponse(Account account, Customer customer);

    // GetAccountBalanceResponse
    GetAccountBalanceResponse toGetAccountBalanceResponse(Account account);
}
