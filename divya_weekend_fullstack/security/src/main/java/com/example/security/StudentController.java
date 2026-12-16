package com.example.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {


   

    @GetMapping
    public String dashboard(){
        return "Welcome to fiit page";
    }

    @GetMapping("/hello")
    public String sayHello(){
        return "hello my  route is working";
    }


    // localhost:8080/welcome/divya

    @GetMapping("/welcome/{name}")
    public String greet(@PathVariable String name ){

        return "Welcome "+ name;
    }

    
}
