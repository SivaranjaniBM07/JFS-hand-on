package com.example.stucouman;

import jakarta.persistence.*;

@Entity
@Table(name="student")
public class StudentModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private String stu_name;
    private Long stu_id;
    private Long cou_id;
    public StudentModel(){}

    public String getStu_name(){
        return stu_name;
    }
    public StudentModel(String stu_name){
        this.stu_name=stu_name;
    }
    public Long getStu_id(){
        return stu_id;
    }
    public Long getCou_id(){
        return cou_id;
    }
}
