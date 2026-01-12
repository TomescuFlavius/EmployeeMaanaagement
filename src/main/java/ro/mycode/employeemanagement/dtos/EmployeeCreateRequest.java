package ro.mycode.employeemanagement.dtos;

import jakarta.validation.constraints.*;

public record EmployeeCreateRequest(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @Email String email,
        @Min(2000) double salary
) {}