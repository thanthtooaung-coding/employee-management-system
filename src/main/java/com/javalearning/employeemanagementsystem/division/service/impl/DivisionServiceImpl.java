package com.javalearning.employeemanagementsystem.division.service.impl;

import com.javalearning.employeemanagementsystem.division.dto.CreateDivisionRequest;
import com.javalearning.employeemanagementsystem.division.dto.DivisionResponse;
import com.javalearning.employeemanagementsystem.division.service.DivisionService;
import com.javalearning.employeemanagementsystem.shared.data.model.Division;
import com.javalearning.employeemanagementsystem.shared.data.repository.jpa.DivisionJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DivisionServiceImpl implements DivisionService {

    private final DivisionJpaRepository divisionJpaRepository;

    @Override
    public DivisionResponse createDivision(CreateDivisionRequest divisionRequest) {
        /*Division division = new Division();
        division.setName(divisionRequest.getName());
        division.setCode(divisionRequest.getCode());*/

        Division division = Division.builder()
                .name(divisionRequest.getName())
                .code(divisionRequest.getCode())
                .build();

        Division savedDivision = divisionJpaRepository.save(division);
        /*return new DivisionResponse(
                savedDivision.getId(),
                savedDivision.getName(),
                savedDivision.getCode()
        );*/
        return DivisionResponse.builder()
                .id(savedDivision.getId())
                .name(savedDivision.getName())
                .code(savedDivision.getCode())
                .build();
    }
}
