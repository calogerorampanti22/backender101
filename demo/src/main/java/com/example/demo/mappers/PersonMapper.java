package com.example.demo.mappers;

import com.example.demo.controllers.Person.requests.CreatePersonRequest;
import com.example.demo.controllers.Person.responses.CreatePersonResponse;
import com.example.demo.entities.Person;
import com.example.demo.entities.Profession;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PersonMapper {
    // Create Request
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "profession", source = "profession")
    Person toEntity(CreatePersonRequest request, Profession profession);

    // Create Response
    @Mapping(target = "professionName", source = "profession.name")
    CreatePersonResponse toDTO(Person person);
}
