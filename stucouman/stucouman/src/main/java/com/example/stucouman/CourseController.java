package com.example.stucouman;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {
    private final CourseService courseservice;

    public CourseController(CourseService courseservice)
    {
        this.courseservice = courseservice;
    }

    @GetMapping
    public List<CourseModel> getCourse()
    {
        return courseservice.findAll();
    }

    @PostMapping
    public CourseModel placeCourse(@RequestBody CourseModel course)
    {
        return courseservice.save(course);
    }


}

