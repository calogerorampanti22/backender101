package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.response.customer.GetCustomerInfoResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Customer;
import calogerorampanti.backender101_esercizio9.exceptions.CustomerNotFoundException;
import calogerorampanti.backender101_esercizio9.mappers.CustomerMapper;
import calogerorampanti.backender101_esercizio9.repositories.AccountsRepository;
import calogerorampanti.backender101_esercizio9.repositories.CustomersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomersRepository customersRepository;

    private final AccountsRepository accountsRepository;

    private final CustomerMapper customerMapper;

    public CustomerServiceImpl(CustomersRepository customersRepository, AccountsRepository accountsRepository, CustomerMapper customerMapper) {
        this.customersRepository = customersRepository;
        this.accountsRepository = accountsRepository;
        this.customerMapper = customerMapper;
    }

    @Override
    public GetCustomerInfoResponse getCustomer(UUID customerId) {
        // Recupero il cliente dal database
        Optional<Customer> customer = customersRepository.findById(customerId);

        // Controllo se un cliente con quell'id è presente sul database. Se non lo è ritorno un'eccezione NOT_FOUND
        if (customer.isEmpty()) {
            throw new CustomerNotFoundException("Customer with id " + customerId + " not found");
        }

        List<Account> relatedAccounts = accountsRepository.findAllByCustomerId(customerId);

        return customerMapper.customerToGetCustomerInfoResponse(customer.get(), relatedAccounts);
    }
}
