package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.requests.customer.CreateNewCustomerRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.customer.CreateNewCustomerResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.customer.GetCustomerInfoResponse;

import java.util.UUID;

public interface CustomerService {
    GetCustomerInfoResponse getCustomer(UUID customerId);

    CreateNewCustomerResponse createNewCustomer(CreateNewCustomerRequest request);
}
