package com.hospital.clinic.controller.services;


import org.springframework.stereotype.Service;

@Service
public class PatientService {


    public String printName(String name){
        return name.toUpperCase();
    }
}
