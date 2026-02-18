package com.microservice.gestion_des_evaluations;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mic5/evaluations")
public class Gestion_des_EvaluationsRestAPI {
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello microservice 5";
    }
}
