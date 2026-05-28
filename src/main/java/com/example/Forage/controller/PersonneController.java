package com.example.Forage.controller;

import com.example.Forage.service.PersonneService;
import com.example.Forage.model.PersonneModel;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/personne")
public class PersonneController {

     private final PersonneService personneService;

    public PersonneController(PersonneService personneService) {
        this.personneService = personneService;
    }

   

}
