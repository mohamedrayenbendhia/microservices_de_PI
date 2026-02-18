package com.microservice.gestion_des_competences;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mic3/compétences")
public class Gestion_des_CompetencesRestAPI {
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello microservice 3";
    }
}
