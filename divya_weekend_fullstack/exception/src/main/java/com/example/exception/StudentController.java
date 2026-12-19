package com.example.exception;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {


    @GetMapping("/hello")
    public  String greet(){
        return "Welcome to our page";
    }


    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id){

        if(id == 1){
            return new Student(1, "Sathish");
        }

        throw  new StudentNotFoundException("No student found");
    }










    @GetMapping("/test")
    public String test(){
        
        try{

             int a = 10;
              int b = 0;

             int result = a /b;
        }catch(){
            return "Error occured";
        }
    
            
           return "Result: "+ result;
         
    }


    @GetMapping("/test1")
    public String tests(){

              int a = 10;
              int b = 0;

              int arr[] = {1,2,3,4};

         

            //  int result = a /b;


           return "Result: "+ arr[10];
        
    }

    
}
