package com.example.stucouman;



import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Service
public class StudentService {
    private final StudentRepository studentrepo;

    public StudentService(StudentRepository studentrepo)
    {
        this.studentrepo = studentrepo;
    }

    public StudentModel save(StudentModel student)
    {
        return studentrepo.save(student);
    }

    public List<StudentModel> findAll()
    {
        return studentrepo.findAll();
    }
}


