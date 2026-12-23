package calogerorampanti.backender101_esercizio9.controllers;

import calogerorampanti.backender101_esercizio9.dtos.response.customer.GetCustomerInfoResponse;
import calogerorampanti.backender101_esercizio9.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/me")
    public ResponseEntity<GetCustomerInfoResponse> getCustomerInfo(@AuthenticationPrincipal Jwt jwt) {

        UUID customerId = UUID.fromString(jwt.getClaimAsString("customerId"));

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(customerService.getCustomer(customerId));
    }
}
