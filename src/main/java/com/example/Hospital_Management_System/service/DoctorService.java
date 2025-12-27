package com.example.Hospital_Management_System.service;
import com.example.Hospital_Management_System.models.Doctor;
import com.example.Hospital_Management_System.repository.DoctorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class DoctorService {
    private static final Logger logger= LoggerFactory.getLogger(DoctorService.class);
    @Autowired
    private DoctorRepository doctorRepository;
    public Page<Doctor> getAllDoctors(int page,int size){
        try{
            System.out.println("into service layer");
            Pageable pageable = PageRequest.of(page,size);
            return  doctorRepository.findAll(pageable);
        }catch(Exception e) {
            System.out.println("Error message  : " + e.getMessage());
            return null;
        }
    }
    public Doctor getDoctorById(Long id){
        try{
            return null;
        } catch (RuntimeException e) {
            System.out.println("Error message  : " + e.getMessage());
            return null;
        }
    }
    public Doctor createDoctor(Doctor doctor){
        try{
            return doctorRepository.save(doctor);
        } catch (RuntimeException e) {
            System.out.println("Error message  : " + e.getMessage());
            return null;
        }
    }
    public Doctor deleteDoctorById(Long id){
        try{
            return null;
        } catch (RuntimeException e) {
            System.out.println("Error message  : " + e.getMessage());
            return null;
        }
    }
    public Doctor updateDoctorById(Long id, Doctor doctor){
        try{
            return null;
        } catch (RuntimeException e) {
            System.out.println("Error message  : " + e.getMessage());
            return null;
        }
    }
}
