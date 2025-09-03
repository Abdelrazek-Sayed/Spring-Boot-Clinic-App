package com.hospital.clinic.models;


import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PatientModel {


    List<String> names = new ArrayList<>();

    PatientModel(){
        names.add("ali");
        names.add("ahmed");
        names.add("sayed");
        names.add("khaled");
    }
    public String getPatientFromDatabase(){
          return  names.get(2);
    }

    public List<String> getNames(){
          return  names;
    }

}
