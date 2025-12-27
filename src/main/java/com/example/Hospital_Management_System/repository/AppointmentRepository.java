package com.example.Hospital_Management_System.repository;

import com.example.Hospital_Management_System.models.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDoctorId(long doctorId);
    List<Appointment> findByPatientId(long patientId);
    List<Appointment> findByDate(String date);
    long countByDate(String date);
}
