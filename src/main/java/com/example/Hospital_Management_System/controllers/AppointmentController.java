package com.example.Hospital_Management_System.controllers;

import com.example.Hospital_Management_System.models.Appointment;
import com.example.Hospital_Management_System.service.AppointmentService;
import com.example.Hospital_Management_System.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private WebhookService webhookService;

    // Fixed mapping between demo users and their doctor/patient IDs (for default view, not for search)
    private Long getDoctorIdForUser(String username) {
        if ("doctor".equals(username)) {
            return 1L; // doctor user represents doctorId = 1 (adjust to your data)
        }
        return null;
    }

    private Long getPatientIdForUser(String username) {
        if ("patient".equals(username)) {
            return 1L; // patient user represents patientId = 1 (adjust to your data)
        }
        return null;
    }

    // LIST – default view per user
    @GetMapping
    public List<Appointment> getAllAppointments(Authentication authentication) {
        String username = authentication.getName();
        System.out.println("Fetching appointments for user: " + username);

        if ("admin".equals(username)) {
            // Admin: see all appointments
            return appointmentService.getAllAppointments();
        }

        if ("doctor".equals(username)) {
            Long doctorId = getDoctorIdForUser(username);
            return appointmentService.searchAppointments(doctorId, null, null);
        }

        if ("patient".equals(username)) {
            Long patientId = getPatientIdForUser(username);
            return appointmentService.searchAppointments(null, patientId, null);
        }

        return List.of();
    }

    // CREATE – allowed for admin + doctor (enforced in SecurityConfig)
    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointmentRequest,
                                         Authentication authentication) {
        String username = authentication.getName();
        System.out.println("Creating appointment by user: " + username);

        // Optional: if you want doctor user to always set their own doctorId
        if ("doctor".equals(username)) {
            Long doctorId = getDoctorIdForUser(username);
            appointmentRequest.setDoctorId(doctorId);
        }

        Appointment appointment = appointmentService.createAppointment(appointmentRequest);

        Map<String, Object> payload = new HashMap<>();
        payload.put("appointmentId", appointment.getId());
        payload.put("patientId", appointment.getPatientId());
        payload.put("doctorId", appointment.getDoctorId());
        payload.put("appointmentDate", appointment.getDate());

        String webhookURL = "http://localhost:8083/webhook";
        webhookService.sendWebhook(webhookURL, payload);

        return appointment;
    }

    // GET by ID – only own appointments for doctor/patient
    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id,
                                          Authentication authentication) {
        String username = authentication.getName();
        System.out.println("Fetching appointment by ID : " + id + " for user " + username);

        Appointment appt = appointmentService.getAppointmentById(id);
        if (appt == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found");
        }

        if ("admin".equals(username)) {
            return appt;
        }

        if ("doctor".equals(username)) {
            Long doctorId = getDoctorIdForUser(username);
            if (!doctorId.equals(appt.getDoctorId())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your appointment");
            }
            return appt;
        }

        if ("patient".equals(username)) {
            Long patientId = getPatientIdForUser(username);
            if (!patientId.equals(appt.getPatientId())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your appointment");
            }
            return appt;
        }

        throw new ResponseStatusException(HttpStatus.FORBIDDEN);
    }

    // DELETE – admin + doctor (only own appointments)
    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id,
                                  Authentication authentication) {
        String username = authentication.getName();
        System.out.println("Deleting appointment by ID : " + id + " for user " + username);

        Appointment appt = appointmentService.getAppointmentById(id);
        if (appt == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found");
        }

        if ("admin".equals(username)) {
            appointmentService.deleteAppointmentById(id);
            return;
        }

        if ("doctor".equals(username)) {
            Long doctorId = getDoctorIdForUser(username);
            if (!doctorId.equals(appt.getDoctorId())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your appointment");
            }
            appointmentService.deleteAppointmentById(id);
            return;
        }

        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed to delete");
    }

    // UPDATE – admin + doctor (only own appointments)
    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id,
                                         @RequestBody Appointment appointment,
                                         Authentication authentication) {
        String username = authentication.getName();
        System.out.println("Updating appointment by ID : " + id + " for user " + username);

        Appointment existing = appointmentService.getAppointmentById(id);
        if (existing == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found");
        }

        if ("admin".equals(username)) {
            return appointmentService.updateAppointmentById(id, appointment);
        }

        if ("doctor".equals(username)) {
            Long doctorId = getDoctorIdForUser(username);
            if (!doctorId.equals(existing.getDoctorId())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your appointment");
            }
            // Ensure doctor cannot reassign to another doctor
            appointment.setDoctorId(doctorId);
            return appointmentService.updateAppointmentById(id, appointment);
        }

        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not allowed to update");
    }

    // SEARCH – use ids from query exactly as given
    @GetMapping("/search")
    public List<Appointment> searchAppointments(
            @RequestParam(required = false) Long doctorId,
            @RequestParam(required = false) Long patientId,
            @RequestParam(required = false) String date,
            Authentication authentication) {

        String username = authentication.getName();
        System.out.println("Searching appointments for user " + username +
                " - doctorId: " + doctorId + ", patientId: " + patientId + ", date: " + date);

        // Admin: full freedom
        if ("admin".equals(username)) {
            return appointmentService.searchAppointments(doctorId, patientId, date);
        }

        // Doctor: allow searching any doctorId / patientId
        if ("doctor".equals(username)) {
            return appointmentService.searchAppointments(doctorId, patientId, date);
        }

        // Patient: allow searching any patientId (or you can restrict here later)
        if ("patient".equals(username)) {
            return appointmentService.searchAppointments(doctorId, patientId, date);
        }

        throw new ResponseStatusException(HttpStatus.FORBIDDEN);
    }
}
