package com.example.stucouman;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService stu_ser;

    public StudentController(StudentService stu_ser){
        this.stu_ser=stu_ser;
    }
    @GetMapping
    public List<StudentModel> getAll(){
        return stu_ser.findAll();
    }

    @PostMapping
    public StudentModel stu_add(@RequestBody StudentModel s){
        return stu_ser.save(s);
    }


}
