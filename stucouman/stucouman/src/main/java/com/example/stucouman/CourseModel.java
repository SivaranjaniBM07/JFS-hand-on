package com.example.stucouman;


import jakarta.persistence.*;

@Entity
@Table(name="course")
public class CourseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long cou_id;
    private String cou_name;
    private Long stu_id;
    public CourseModel(){}

    public CourseModel(String cou_name){
        this.cou_name=cou_name;
    }

    public String getCou_name(){
        return cou_name;
    }

    public Long getCou_id(){
         return cou_id;
    }

    public Long getStu_id(){
        return stu_id;
    }
}
