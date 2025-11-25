package com.javalearning.employeemanagementsystem.division.service;

import com.javalearning.employeemanagementsystem.division.dto.CreateDivisionRequest;
import com.javalearning.employeemanagementsystem.division.dto.DivisionResponse;

public interface DivisionService {
    DivisionResponse createDivision(CreateDivisionRequest divisionRequest);
}
