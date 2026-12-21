package calogerorampanti.backender101_esercizio9.mappers;

import calogerorampanti.backender101_esercizio9.dtos.response.auth.RegisterResponse;
import calogerorampanti.backender101_esercizio9.entities.Customer;
import calogerorampanti.backender101_esercizio9.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthMapper {

    RegisterResponse toRegisterResponse(Customer customer, User user);
}
