package com.example.Hospital_Management_System.controllers;

import com.example.Hospital_Management_System.models.DashboardSummary;
import com.example.Hospital_Management_System.repository.AppointmentRepository;
import com.example.Hospital_Management_System.repository.PatientRepository;
import com.example.Hospital_Management_System.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @GetMapping("/summary")
    public DashboardSummary getSummary() {
        return new DashboardSummary(
                patientRepository.count(),
                doctorRepository.count(),
                appointmentRepository.count(),
                appointmentRepository.countByDate(java.time.LocalDate.now().toString())
        );
    }

}
