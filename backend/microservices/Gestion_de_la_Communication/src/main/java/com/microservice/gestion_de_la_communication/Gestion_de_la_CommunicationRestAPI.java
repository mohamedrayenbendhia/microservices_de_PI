package com.microservice.gestion_de_la_communication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mic7/communications")
public class Gestion_de_la_CommunicationRestAPI {
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello microservice 7";
    }
}
