package com.example.demo.mappers;

import com.example.demo.controllers.Profession.requests.ProfessionRequest;
import com.example.demo.controllers.Profession.responses.ProfessionResponse;
import com.example.demo.entities.Profession;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProfessionMapper {
    // Profession Request
    @Mapping(target = "id", ignore = true)
    Profession toEntity(ProfessionRequest request);

    // Profession Response
    ProfessionResponse toDto(Profession profession);
    List<ProfessionResponse> toDto(List<Profession> professions);
}
