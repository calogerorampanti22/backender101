package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.requests.auth.LoginRequest;
import calogerorampanti.backender101_esercizio9.dtos.requests.auth.RegisterRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.auth.LoginResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.auth.RegisterResponse;
import calogerorampanti.backender101_esercizio9.entities.Customer;
import calogerorampanti.backender101_esercizio9.entities.Role;
import calogerorampanti.backender101_esercizio9.entities.User;
import calogerorampanti.backender101_esercizio9.exceptions.CustomerAlreadyExistsException;
import calogerorampanti.backender101_esercizio9.exceptions.UsernameAlreadyExistsException;
import calogerorampanti.backender101_esercizio9.mappers.AuthMapper;
import calogerorampanti.backender101_esercizio9.mappers.CustomerMapper;
import calogerorampanti.backender101_esercizio9.repositories.CustomersRepository;
import calogerorampanti.backender101_esercizio9.repositories.UsersRepository;
import calogerorampanti.backender101_esercizio9.security.TokenIssuerService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthServiceImpl implements AuthService {

    private final UsersRepository usersRepository;

    private final CustomersRepository customersRepository;

    private final AuthMapper authMapper;

    private final CustomerMapper customerMapper;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final TokenIssuerService tokenIssuerService;

    public AuthServiceImpl(UsersRepository usersRepository, CustomersRepository customersRepository, AuthMapper authMapper,
                           CustomerMapper customerMapper, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager,
                           TokenIssuerService tokenIssuerService) {
        this.usersRepository = usersRepository;
        this.customersRepository = customersRepository;
        this.authMapper = authMapper;
        this.customerMapper = customerMapper;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenIssuerService = tokenIssuerService;
    }

    @Override
    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        // Controllo se esiste già uno User con lo username passato nella request
        if(usersRepository.existsByUsername(request.username())) {
            throw new UsernameAlreadyExistsException("Username " + request.username() + " is already taken. Please choose another one");
        }

        // Ricavo il Customer dalla request
        Customer customerToRegister = customerMapper.toCustomer(request);


        // Controllo se esiste già un cliente con lo stesso taxId
        if(customersRepository.existsByTaxId(customerToRegister.getTaxId())) { // Se esiste già ritorno un'eccezione CONFLICT
            throw new CustomerAlreadyExistsException("Customer with taxId " + customerToRegister.getTaxId() + " already exists");
        }

        // Aggiungo il timestamp
        customerToRegister.setCreatedAt(LocalDateTime.now());

        // Creo il nuovo Customer
        Customer newCustomer = customersRepository.save(customerToRegister);

        // Creo il nuovo User
        User newUser = User.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .role(Role.USER)
                .customerId(newCustomer.getCustomerId())
                .build();

        usersRepository.save(newUser);

        return authMapper.toRegisterResponse(newCustomer, newUser);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        // Verifico le credenziali
        Authentication authentication = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(
                        request.username(),
                        request.password())
        );

        // Genero il JWT
        String token = tokenIssuerService.issueToken(authentication);

        // Ritorno il token
        return new LoginResponse(token);
    }
}
