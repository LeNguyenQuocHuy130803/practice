package com.example.Practice_SpringBoot.dtos;


import com.example.Practice_SpringBoot.entities.Employer;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateEmployerRequestDto {

    @Size (min = 6, max = 160, message = "Họ và tên phải từ 6 đến 160 ký tự")
    private String fullName;

    @Email (message = "Email không hợp lệ")
    private String email;

    @Pattern( regexp = "\\d{10}", message = "Số điện thoại không hợp lệ phải đủ 10 kí tự")
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private Employer.Gender gender;
    private Boolean active;
    private String password;
}
