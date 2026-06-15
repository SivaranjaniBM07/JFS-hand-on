package com.example.coffeebruh;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class coffeeservice {
    private List<coffeemodel> order=new ArrayList<>();
    private int count=1001;
    public coffeemodel placeorder(coffeemodel coffee){
        order.add(coffee);
        coffee.setId("C"+count);
        count++;
        return coffee;
    }
    public List<coffeemodel> getorder(){

        return order;
    }


}
