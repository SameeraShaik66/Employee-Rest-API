package com.example.employee.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PhoneRequest {

    @NotBlank(message = "Phone is required")
    private String phone;
}