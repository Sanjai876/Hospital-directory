package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Modal.Doctor;
import com.example.demo.Controller.DoctorController;
import com.example.demo.Service.DoctorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@CrossOrigin(origins ="http://localhost:5173")
@RestController 
@RequestMapping ("/api")
public class DoctorController{
    private final DoctorService doctorservice;

    public DoctorController(DoctorService doctorservice){
        this.doctorservice=doctorservice;
    }

    @GetMapping("/doctor")
    public ResponseEntity<List<Doctor>> getAll() {
        
        return ResponseEntity.ok(doctorservice.getAll());
    }

    @GetMapping("/doctor/{id}")
    public ResponseEntity<Doctor>getdoctorById(@PathVariable Long id){

        return  doctorservice.getdoctorById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());

    } 

    @PostMapping("/doctor")
    public ResponseEntity<Doctor>adddoctor(@RequestBody Doctor doctor){
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorservice.adddoctor(doctor));
    }

    @PutMapping("/doctor/{id}")
    public ResponseEntity<Doctor>updatedoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
        System.out.println(doctor);    
        return doctorservice.updatedoctor(id,doctor)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }
    

    @DeleteMapping ("/doctor/{id}")
        public ResponseEntity<String> deletedoctor(@PathVariable Long id){
            if(doctorservice.deletedoctor(id)){
                return ResponseEntity.ok("Doctor Deleted");
            }
            return ResponseEntity.notFound().build();
        }
    
}