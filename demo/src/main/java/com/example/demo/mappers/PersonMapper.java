package com.example.demo.mappers;

import com.example.demo.controllers.Person.requests.CreatePersonRequest;
import com.example.demo.controllers.Person.responses.PersonResponse;
import com.example.demo.entities.Person;
import com.example.demo.entities.Profession;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonMapper {
    // Create Request
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "profession", source = "profession")
    Person toEntity(CreatePersonRequest request, Profession profession);

    // Person Response
    @Mapping(target = "professionName", source = "profession.name")
    PersonResponse toDTO(Person person);

    List<PersonResponse> toDTO(List<Person> people);
}
