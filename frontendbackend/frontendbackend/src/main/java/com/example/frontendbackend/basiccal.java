package com.example.frontendbackend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class basiccal {
    @GetMapping("/calcu/add/{a}/{b}")
     public Map<String,Object> addtion(@PathVariable int a, @PathVariable int b){
        return Map.of("operation","addition","result",a+b);
    }
}

