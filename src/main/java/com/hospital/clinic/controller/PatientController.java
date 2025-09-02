package com.hospital.clinic.controller;


import com.hospital.clinic.controller.services.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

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
    public String printName() {
        return patientService.printName("man");
    }
}
