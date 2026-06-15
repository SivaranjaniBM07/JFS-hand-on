package com.example.coffeebruh;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffee")
public class coffeecontroller {
  private final coffeeservice service;

  public coffeecontroller(coffeeservice service){
      this.service =service;

  }
  @PostMapping
    public coffeemodel placeorder(@RequestBody coffeemodel coffee){
      return service.placeorder(coffee);
  }
  @GetMapping
  public List<coffeemodel> getorder(){
      return service.getorder();

  }
}
