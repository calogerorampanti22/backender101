package calogerorampanti.backender101_esercizio9.mappers;

import calogerorampanti.backender101_esercizio9.dtos.requests.customer.CreateNewCustomerRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.customer.CreateNewCustomerResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.customer.GetCustomerInfoResponse;
import calogerorampanti.backender101_esercizio9.entities.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    // CreateNewCustomerRequest
    Customer toEntity(CreateNewCustomerRequest request);

    // GetCustomerInfoReponse
    GetCustomerInfoResponse customerToGetCustomerInfoResponse(Customer customer);
    CreateNewCustomerResponse customerToCreateNewCustomerResponse(Customer customer);
}
