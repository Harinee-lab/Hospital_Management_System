package com.example.Hospital_Management_System.service;
import com.example.Hospital_Management_System.models.Bill;
import com.example.Hospital_Management_System.models.Patient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class BillService {
    private static final Logger logger= LoggerFactory.getLogger(BillService.class);
    public List<Bill> getAllBills(){
        try{
            System.out.println("into service layer");
            return null;
        }catch(Exception e) {
            System.out.println("Error message  : " + e.getMessage());
            return null;
        }
    }
    public Bill getBillById(Long id){
        try{
            return null;
        } catch (RuntimeException e) {
            System.out.println("Error message  : " + e.getMessage());
            return null;
        }
    }
    public Bill createBil(Bill bill){
        try{
            return null;
        } catch (RuntimeException e) {
            System.out.println("Error message  : " + e.getMessage());
            return null;
        }
    }
    public Bill deleteBillById(Long id){
        try{
            return null;
        } catch (RuntimeException e) {
            System.out.println("Error message  : " + e.getMessage());
            return null;
        }
    }
    public Bill updateBillById(Long id){
        try{
            return null;
        } catch (RuntimeException e) {
            System.out.println("Error message  : " + e.getMessage());
            return null;
        }
    }
}
