package com.example.Practice_SpringBoot.Controllers;


import com.example.Practice_SpringBoot.Services.EmployerService;
import com.example.Practice_SpringBoot.dtos.CreateEmployerRequestDto;
import com.example.Practice_SpringBoot.dtos.EmployerResponseDto;
import com.example.Practice_SpringBoot.dtos.UpdateEmployerRequestDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/api/employees")
public class EmployerController {

    private final EmployerService employerService;

    @Autowired
    public EmployerController(EmployerService employerService) {
        this.employerService = employerService;
    }


    @PostMapping
    public EmployerResponseDto createEmployer (@RequestBody @Valid CreateEmployerRequestDto createEmployerRequestDto) {
        return employerService.createEmployer(createEmployerRequestDto);
    }

//    gettall
    @GetMapping
    public List<EmployerResponseDto> getAllEmployers() {
        return employerService.getAllEmployers();
    }

//    getByid

    @GetMapping ("/{id}")
    public EmployerResponseDto getEmployerById (@PathVariable Long id){
        return  this.employerService.getEmployerById(id);
    }

//    update
    @PutMapping ("/{id}")
    public EmployerResponseDto updateEmployer (@PathVariable Long id, @RequestBody @Valid UpdateEmployerRequestDto updateEmployerRequestDto) {
        return employerService.updateEmployer(id, updateEmployerRequestDto);
    }

//    delete
@DeleteMapping("/{id}")
public ResponseEntity<String> deleteEmployer(@PathVariable Long id) {
    employerService.deleteEmployer(id);
    return ResponseEntity.ok("Xóa thành công");
}



}
