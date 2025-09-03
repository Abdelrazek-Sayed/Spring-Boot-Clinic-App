package com.hospital.clinic.services;


import com.hospital.clinic.models.Patient;
import com.hospital.clinic.models.PatientModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientModel patientModel;

    public Patient printName(String name) {
        String patientName = patientModel.getPatientFromDatabase().toUpperCase() + " " + name;
        Patient p = new Patient();
        p.setName(patientName);
        return p;
    }


    public List<Patient> listPatients() {
        ArrayList<Patient> list = new ArrayList<>();

        patientModel.getNames().forEach(name -> list.add(new Patient(name)));
        return list;
    }



}
