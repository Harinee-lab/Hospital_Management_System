package com.example.Hospital_Management_System.controllers;

import com.example.Hospital_Management_System.models.Doctor;
import com.example.Hospital_Management_System.models.Patient;
import com.example.Hospital_Management_System.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;
    @GetMapping
    public Page<Doctor> getAllDoctors(@RequestParam(defaultValue = "2")int page, @RequestParam(defaultValue = "3")int size){
        System.out.println("Fetching all the doctor details");
        return doctorService.getAllDoctors(page,size);
    }
    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        System.out.println("creating doctor");
        return doctorService.createDoctor(doctor);
    }
    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id){
        System.out.println("Fetching doctor by ID");
        return doctorService.getDoctorById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id){
         doctorService.deleteDoctorById(id);

    }
    @PutMapping("/{id}")
    public void updateDoctor(@PathVariable Long id,@RequestBody Doctor  doctor){
        System.out.println("Updating doctors by ID : "+id);
    }
}
