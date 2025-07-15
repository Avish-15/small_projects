package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient,Integer> {

	List<Patient> findByNameContainingIgnoreCaseOrDiagnosisContainingIgnoreCase(String name,String diagnosis);
}
