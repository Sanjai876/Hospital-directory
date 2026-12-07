package com.example.demo.Service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.Modal.Doctor;
import com.example.demo.Repository.DoctorRepository;
@Service 
public class DoctorService {

    private final DoctorRepository docrepo;

    public DoctorService( DoctorRepository docrepo) {
        this.docrepo=docrepo;

    }

    public List<Doctor> getAll(){
        return docrepo.findAll();
    }


    public Optional<Doctor>getdoctorById(Long id){
        return docrepo.findById(id);
    }

    public Doctor adddoctor(Doctor doctor){
        return docrepo.save(doctor);
    }


    public Optional<Doctor>updatedoctor(Long id,Doctor newData){
        return docrepo.findById(id).map(existing ->{
            System.out.println();
            existing.setName(newData.getName());
            existing.setSpecialization(newData.getSpecialization());
            existing.setPhone(newData.getPhone());
            existing.setAvailday(newData.getAvailday());
            return docrepo.save(existing);
        });
    }

    public boolean deletedoctor(Long id){
        if(!docrepo.existsById(id)){
            return false;
        }
        docrepo.deleteById(id);
        return true;
    }
       

}
