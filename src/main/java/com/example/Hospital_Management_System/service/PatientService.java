package com.example.Hospital_Management_System.service;
import com.example.Hospital_Management_System.models.Patient;
import com.example.Hospital_Management_System.repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class PatientService {
    private static final Logger logger= LoggerFactory.getLogger(PatientService.class);
    @Autowired
    private PatientRepository patientRepository;
    public Page<Patient> getAllPatients(int page, int size){
        try{
            System.out.println("into service layer");
            Pageable pageable = PageRequest.of(page,size);
            return  patientRepository.findAll(pageable);
        }catch(Exception e) {
            logger.error("An error occurred while fetching all patients: {}",e.getMessage());
            return null;
        }
    }
    public Patient getPatientById(Long id) {
        try {
            Optional<Patient> patient = patientRepository.findById(id);
            return patient.orElse(null);
        } catch (RuntimeException e) {
            logger.error("An error occurred while fetching patient with Id {} :{}", id, e.getMessage());
            return null;
        }
    }
    public Patient createPatient(Patient patient){
        try{
            patientRepository.save(patient);
            return  patient;
        } catch (RuntimeException e) {
            logger.error("An error occurred while creating patients: {}",e.getMessage());
            return null;
        }
    }
    public Patient deletePatientById(Long id){
        try{
            logger.info("Deleting patient with id :{}",id);
            patientRepository.deleteById(id);
        } catch (RuntimeException e) {
            System.out.println("Error message  : " + e.getMessage());
            logger.error("An error occurred while deleting patient by Id {} : {}",id,e.getMessage());
            return null;
        }
        return null;
    }
    public Patient updatePatientById(Long id,Patient updatedPatient){
        try{
            Optional<Patient> existingPatient =patientRepository.findById(id);
            if(existingPatient.isPresent()){
                Patient p=existingPatient.get();
                p.setName(updatedPatient.getName());
                p.setAge(updatedPatient.getAge());
                p.setGender(updatedPatient.getGender());
                patientRepository.save(p);
                return p;
            }else{
                logger.error("Patient with ID {} not found",id);
                return null;
            }
        } catch (RuntimeException e) {
            System.out.println("Error message  : " + e.getMessage());
            logger.error("An error occurred while updating patient by Id {}: {}",id,e.getMessage());
            return null;
        }
    }
}
