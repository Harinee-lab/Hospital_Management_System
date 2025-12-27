package com.example.Hospital_Management_System.repository;

import com.example.Hospital_Management_System.models.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillRepository extends JpaRepository<Bill,Double> {
}
