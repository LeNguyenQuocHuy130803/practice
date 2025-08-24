package com.example.Practice_SpringBoot.dtos;


import com.example.Practice_SpringBoot.entities.Employer;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployerResponseDto {

    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private Employer.Gender gender;
    private Boolean active;
    private String password;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
