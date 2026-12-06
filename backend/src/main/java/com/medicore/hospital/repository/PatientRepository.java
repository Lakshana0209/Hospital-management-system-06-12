package com.medicore.hospital.repository;
import com.medicore.hospital.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PatientRepository extends JpaRepository<Patient, Long> {}
