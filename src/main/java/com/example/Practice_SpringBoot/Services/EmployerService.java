package com.example.Practice_SpringBoot.Services;


import com.example.Practice_SpringBoot.dtos.CreateEmployerRequestDto;
import com.example.Practice_SpringBoot.dtos.EmployerResponseDto;
import com.example.Practice_SpringBoot.dtos.UpdateEmployerRequestDto;
import com.example.Practice_SpringBoot.entities.Employer;
import com.example.Practice_SpringBoot.repositories.EmployerJpaRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployerService {
    private final EmployerJpaRepository  employerJpaRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public EmployerService(EmployerJpaRepository employerJpaRepository) {
        this.employerJpaRepository = employerJpaRepository;
    }

    private EmployerResponseDto convertDto (Employer employer) {
        EmployerResponseDto employerResponseDto = new EmployerResponseDto();
        employerResponseDto.setId(employer.getId());
        employerResponseDto.setFullName(employer.getFullName());
        employerResponseDto.setEmail(employer.getEmail());
        employerResponseDto.setPhoneNumber(employer.getPhoneNumber());
        employerResponseDto.setDateOfBirth(employer.getDateOfBirth());
        employerResponseDto.setGender(employer.getGender());
        employerResponseDto.setActive(employer.getActive());
        employerResponseDto.setPassword(employer.getPassword());
        employerResponseDto.setCreatedAt(employer.getCreatedAt());
        employerResponseDto.setUpdatedAt(employer.getUpdatedAt());
        return employerResponseDto;

    }

    public EmployerResponseDto createEmployer (CreateEmployerRequestDto createEmployerRequestDto) {
        if ( employerJpaRepository.existsByEmail(createEmployerRequestDto.getEmail())) {
            throw new RuntimeException("Email đã tồn tại");
        }
        Employer employer = new Employer();
        employer.setFullName(createEmployerRequestDto.getFullName());
        employer.setEmail(createEmployerRequestDto.getEmail());
        employer.setPhoneNumber(createEmployerRequestDto.getPhoneNumber());
        employer.setDateOfBirth(createEmployerRequestDto.getDateOfBirth());
        employer.setGender(createEmployerRequestDto.getGender());
        employer.setActive(true);
        employer.setPassword(passwordEncoder.encode(createEmployerRequestDto.getPassword()));
        employer = employerJpaRepository.save(employer);

        return convertDto(employer);

    }

//    gettAll
    public List<EmployerResponseDto> getAllEmployers() {
        List<Employer> employers = employerJpaRepository.findAll();
        return employers.stream().map(this::convertDto).toList();
    }

//    get by id
    public EmployerResponseDto getEmployerById(Long id) {
        Employer employer = employerJpaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhà tuyển dụng với id: " + id));
        return convertDto(employer);
    }


//    update
    public EmployerResponseDto updateEmployer (Long id , UpdateEmployerRequestDto updateEmployerRequestDto) {
        Employer employer = employerJpaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhà tuyển dụng với id: " + id));
        employer.setFullName(updateEmployerRequestDto.getFullName());
        employer.setPhoneNumber(updateEmployerRequestDto.getPhoneNumber());
        employer.setDateOfBirth(updateEmployerRequestDto.getDateOfBirth());
        employer.setGender(updateEmployerRequestDto.getGender());
        employer.setActive(updateEmployerRequestDto.getActive());
        if (updateEmployerRequestDto.getPassword() != null && !updateEmployerRequestDto.getPassword().isEmpty()) {
            employer.setPassword(passwordEncoder.encode(updateEmployerRequestDto.getPassword()));
        }
        employer = employerJpaRepository.save(employer);
        return convertDto(employer);
    }

//    delete

    public void deleteEmployer (Long id) {
        if (!employerJpaRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy Employer với id: " + id);
        }
        employerJpaRepository.deleteById(id);
    }
}
