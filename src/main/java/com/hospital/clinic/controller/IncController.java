package com.hospital.clinic.controller;


import com.hospital.clinic.models.Inc;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/inc")
public class IncController {

    @GetMapping("/getPatientsInc")
    public Inc getPatientsInc() {
//        Inc c = new Inc();
//        c.setId(UUID.randomUUID());
//        c.setAge(23);
//        c.setName(UUID.randomUUID().toString());

        // builder pattern
        Inc c = Inc.builder()
                .name("man or man")
                .age(32)
                .id(UUID.randomUUID())
                .build();
        return  c;
    }


}