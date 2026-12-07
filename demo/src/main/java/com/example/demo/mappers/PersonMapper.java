package com.example.demo.mappers;

import com.example.demo.controllers.Person.requests.PersonRequest;
import com.example.demo.controllers.Person.responses.PersonResponse;
import com.example.demo.entities.Person;
import com.example.demo.entities.Profession;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonMapper {
    // Person Request
    @Mapping(target = "id", ignore = true)
    Person toEntity(PersonRequest request);

    // Person Response
    PersonResponse toDTO(Person person);

    List<PersonResponse> toDTO(List<Person> people);
}
