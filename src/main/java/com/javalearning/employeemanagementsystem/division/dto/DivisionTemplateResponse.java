package com.javalearning.employeemanagementsystem.division.dto;

import com.javalearning.employeemanagementsystem.shared.data.enums.StatusInfo;

import java.util.List;

public record DivisionTemplateResponse(
        List<StatusInfo> statusOptions
) {}
