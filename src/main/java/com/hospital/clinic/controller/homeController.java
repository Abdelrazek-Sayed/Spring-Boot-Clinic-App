package com.hospital.clinic.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class homeController {

    @RequestMapping("/")
    public String home() {
       return "Allah Akbar ,Alhamdu llah Alsalam Alikom Wa Rahmat Allah Wa Brarkatoh";
    }
}
