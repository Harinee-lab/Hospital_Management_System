package com.example.Hospital_Management_System.models;

public class DashboardSummary {
    private long totalPatients;
    private long totalDoctors;
    private long totalAppointments;
    private long todayAppointments;

    public DashboardSummary(long totalPatients, long totalDoctors, long totalAppointments, long todayAppointments) {
        this.totalPatients = totalPatients;
        this.totalDoctors = totalDoctors;
        this.totalAppointments = totalAppointments;
        this.todayAppointments = todayAppointments;
    }

    public long getTotalPatients() { return totalPatients; }
    public long getTotalDoctors() { return totalDoctors; }
    public long getTotalAppointments() { return totalAppointments; }
    public long getTodayAppointments() { return todayAppointments; }
}
