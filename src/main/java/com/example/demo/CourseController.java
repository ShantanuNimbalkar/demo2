package com.example.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class CourseController {

    @Autowired
    private CurrencyServiceConfiguration currencyServiceConfiguration;

    @GetMapping("/courses")
    public List<Course> retrieveAllCourses(){
        return Arrays.asList(
          new Course(1L,"Learn AWS","in28Minutes"),
                new Course(2L,"Learn DevOps","in28Minutes"),
                new Course(3L,"Learn Azure","in28Minutes"),
                new Course(4L,"Learn Azure","in28Minutes")
        );
    }

    @GetMapping("/currency-configuration")
    public CurrencyServiceConfiguration getCurrencyServiceConfiguration(){
        return currencyServiceConfiguration;
    }
}
