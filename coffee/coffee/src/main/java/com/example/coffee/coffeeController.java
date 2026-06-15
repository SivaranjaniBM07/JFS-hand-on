package com.example.coffee;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffee")
public class coffeeController {
    private final coffeestore service;
    public coffeeController(coffeestore service){
        this.service=service;
    }

    @PostMapping("/type")
    public String orderCoffee(@PathVariable String type){
        return service.orderCoffee(type);
    }

    @GetMapping
    public List<String> getOrders(){
        return service.getOrders();
    }
}
