package com.example.demo.Repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Modal.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor,Long>{

    Optional<Doctor> findByName(String name);

    void deleteByName(String name);

    boolean existsByname(String name);

    
}