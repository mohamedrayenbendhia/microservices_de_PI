package com.microservice.gestion_des_offres_demploi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mic2/offres_d'emplois")
public class Gestion_des_Offres_DemploiRestAPI {
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello microservice 2";
    }
}
