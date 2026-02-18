package com.microservice.gestion_des_reclamations;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mic6/reclamations")
public class Gestion_des_ReclamationsRestAPI {
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello microservice 6";
    }
}
