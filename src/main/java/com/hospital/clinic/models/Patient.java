package com.hospital.clinic.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Patient {

    @JsonProperty("firstname")
    
    private String name;

    public Patient(String name) {
        this.name = name;
    }

    public Patient() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
