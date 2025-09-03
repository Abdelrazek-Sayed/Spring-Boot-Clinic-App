package com.hospital.clinic.controller;


import com.hospital.clinic.models.Patient;
import com.hospital.clinic.services.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class PatientController {
    @Autowired
    private PatientService patientService;

    @GetMapping("/patient-name/{name}")
    public String patientName(@PathVariable String name) {
        return "hello " + name;
     }


    @GetMapping("/print-name/{name}")
    public void printName(@PathVariable String name) {
        System.out.println("hello " + name);
    }

    @GetMapping("/print-name-upper")
    public ResponseEntity printName() {
        return ResponseEntity.ok(patientService.printName("man"));
    }

    @GetMapping("/list-patients")
    public ResponseEntity listPatients() {
        return ResponseEntity.ok(patientService.listPatients());
    }

    @PostMapping("/add-new-patient")
    public ResponseEntity addPatient(@RequestBody Patient patient) {
        return ResponseEntity.ok(patient);
    }
}
