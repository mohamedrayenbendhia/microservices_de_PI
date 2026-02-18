package com.microservice.gestion_des_utilisateurs;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mic1/utilisateurs")
public class Gestion_des_UtilisateursRestAPI {
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello microservice 1";
    }
}
