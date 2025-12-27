package com.example.Hospital_Management_System.service;

import com.example.Hospital_Management_System.models.Appointment;
import com.example.Hospital_Management_System.models.Patient;
import com.example.Hospital_Management_System.repository.AppointmentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;
    private static final Logger logger= LoggerFactory.getLogger(AppointmentService.class);
    public List<Appointment> getAllAppointments(){
        try{
            logger.info("Fetching all appointments");
            return appointmentRepository.findAll();
        }catch(Exception e) {
            logger.error("Error in getAllAppointments: {}", e.getMessage(), e);
            throw e;
        }
    }
    public Appointment getAppointmentById(Long id) {
        try {
            logger.info("Fetching appointment by id: {}", id);
            return appointmentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Appointment not found with id " + id));
        } catch (RuntimeException e) {
            logger.error("Error in getAppointmentById: {}", e.getMessage(), e);
            throw e;
        }
    }
    public Appointment createAppointment(Appointment appointment){
        try{
            logger.info("Creating appointment: {}", appointment);
            return appointmentRepository.save(appointment);   // this is the key line
        } catch (RuntimeException e) {
            System.out.println("Error message  : " + e.getMessage());
            return null;
        }
    }
    public void deleteAppointmentById(Long id) {
        try {
            logger.info("Deleting appointment by id: {}", id);
            appointmentRepository.deleteById(id);
        } catch (RuntimeException e) {
            logger.error("Error in deleteAppointmentById: {}", e.getMessage(), e);
            throw e;
        }
    }
    public Appointment updateAppointmentById(Long id, Appointment updated) {
        try {
            logger.info("Updating appointment by id: {}", id);
            Appointment existing = appointmentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Appointment not found with id " + id));

            existing.setPatientId(updated.getPatientId());
            existing.setDoctorId(updated.getDoctorId());
            existing.setDate(updated.getDate());

            return appointmentRepository.save(existing);
        } catch (RuntimeException e) {
            logger.error("Error in updateAppointmentById: {}", e.getMessage(), e);
            throw e;
        }
    }
    public List<Appointment> searchAppointments(Long doctorId, Long patientId, String date) {
        if (doctorId != null) {
            return appointmentRepository.findByDoctorId(doctorId);
        } else if (patientId != null) {
            return appointmentRepository.findByPatientId(patientId);
        } else if (date != null) {
            return appointmentRepository.findByDate(date);
        }
        return appointmentRepository.findAll();
    }

}
