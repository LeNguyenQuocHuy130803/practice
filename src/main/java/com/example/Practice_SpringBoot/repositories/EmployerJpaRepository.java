package com.example.Practice_SpringBoot.repositories;

import com.example.Practice_SpringBoot.entities.Employer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployerJpaRepository extends JpaRepository <Employer, Long> {
     boolean existsByEmail(String email);

}
