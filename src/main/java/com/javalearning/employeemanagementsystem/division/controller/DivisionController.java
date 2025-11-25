package com.javalearning.employeemanagementsystem.division.controller;

import com.javalearning.employeemanagementsystem.division.dto.CreateDivisionRequest;
import com.javalearning.employeemanagementsystem.division.dto.DivisionResponse;
import com.javalearning.employeemanagementsystem.division.dto.DivisionTemplateResponse;
import com.javalearning.employeemanagementsystem.division.service.DivisionService;
import com.javalearning.employeemanagementsystem.shared.data.enums.Status;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees/divisions")
@AllArgsConstructor
public class DivisionController {

    private final DivisionService divisionService;

    @GetMapping("/template")
    public DivisionTemplateResponse getDivisionTemplate() {
        return new DivisionTemplateResponse(
                Status.listInfo()
        );
    }

    @PostMapping
    public DivisionResponse createDivision(
            @RequestBody CreateDivisionRequest createDivisionRequest
    ) {
        return divisionService.createDivision(createDivisionRequest);
    }
}
