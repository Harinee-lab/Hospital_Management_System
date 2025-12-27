package com.example.Hospital_Management_System.controllers;

import com.example.Hospital_Management_System.models.Patient;
import com.example.Hospital_Management_System.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {
    @Autowired
    private PatientService patientService;
    @GetMapping
    public Page<Patient> getAllPatients(@RequestParam(defaultValue = "0")int page, @RequestParam(defaultValue = "3")int size){
        System.out.println("Fetching all the patient details");
        return patientService.getAllPatients(page,size);
    }
    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) {
        System.out.println("creating patient");
        return patientService.createPatient(patient);
    }
    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id){
        System.out.println("Fetching patient by ID");
        return patientService.getPatientById(id);
    }
    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id){
        patientService.deletePatientById(id);
    }
    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id,@RequestBody Patient patient){
        System.out.println("Updating patients by ID : "+id);
        return patientService.updatePatientById(id,patient);
    }

}
