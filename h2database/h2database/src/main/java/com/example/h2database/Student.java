package com.example.h2database;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @GeneratedValue
    private Long id;
    private String name;

    // required by JPA (hibernate uses it internally)
    public Student(){}
    //convenience constructor for quick object creation
    public Student(String name){
        this.name=name;
    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }
}
