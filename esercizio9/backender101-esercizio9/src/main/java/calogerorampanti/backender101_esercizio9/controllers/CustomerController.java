package calogerorampanti.backender101_esercizio9.controllers;

import calogerorampanti.backender101_esercizio9.dtos.requests.customer.CreateNewCustomerRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.customer.CreateNewCustomerResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.customer.GetCustomerInfoResponse;
import calogerorampanti.backender101_esercizio9.services.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @GetMapping("/{customerId}")
    public ResponseEntity<GetCustomerInfoResponse> getCustomerInfo(@Valid @PathVariable UUID customerId) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerService.getCustomer(customerId));
    }

    @PostMapping("/create")
    public ResponseEntity<CreateNewCustomerResponse> createNewCustomer(@Valid @RequestBody CreateNewCustomerRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(customerService.createNewCustomer(request));
    }
}
