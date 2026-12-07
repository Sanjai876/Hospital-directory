package com.example.demo.Modal;

import jakarta.persistence.Table;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Table(name = "doctor")
public class Doctor {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String specialization;
    private String phone;
    private String availday;

    
    public Doctor() {
    }


    public Doctor(String name, String specialization, String phone, String availday) {
        this.name = name;
        this.specialization = specialization;
        this.phone = phone;
        this.availday = availday;
    }

    
    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSpecialization() {
        return specialization;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getAvailday() {
        return availday;
    }
    public void setAvailday(String availday) {
       this.availday = availday;
    }

    @Override
    public String toString() {
        return "doctor [ id=" + ",name=" + name + ", specialization=" + specialization + ", phone=" + phone + ",Availday=" + availday + "]";
    }



    
}
