package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.requests.customer.CreateNewCustomerRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.customer.CreateNewCustomerResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.customer.GetCustomerInfoResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Customer;
import calogerorampanti.backender101_esercizio9.exceptions.CustomerAlreadyExistsException;
import calogerorampanti.backender101_esercizio9.exceptions.CustomerNotFoundException;
import calogerorampanti.backender101_esercizio9.mappers.CustomerMapper;
import calogerorampanti.backender101_esercizio9.repositories.AccountsRepository;
import calogerorampanti.backender101_esercizio9.repositories.CustomersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomersRepository customersRepository;

    @Autowired
    private AccountsRepository accountsRepository;

    @Autowired
    private CustomerMapper customerMapper;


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

    @Override
    public CreateNewCustomerResponse createNewCustomer(CreateNewCustomerRequest request) {

        // Converto in Entity
        Customer newCustomer = customerMapper.toEntity(request);

        // Controllo se esiste già un cliente con lo stesso taxId
        if(customersRepository.existsByTaxId(newCustomer.getTaxId())) { // Se esiste già ritorno un'eccezione CONFLICT
            throw new CustomerAlreadyExistsException("Customer with taxId " + newCustomer.getTaxId() + " already exists");
        }

        // Aggiungo il timestamp
        newCustomer.setCreatedAt(LocalDateTime.now());

        return customerMapper.customerToCreateNewCustomerResponse(customersRepository.save(newCustomer));
    }
}
