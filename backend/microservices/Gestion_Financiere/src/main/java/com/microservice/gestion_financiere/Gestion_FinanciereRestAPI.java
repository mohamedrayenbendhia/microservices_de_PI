package com.microservice.gestion_financiere;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mic4/financieres")
public class Gestion_FinanciereRestAPI {
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello microservice 4";
    }
}
