package com.example.multifile;

import java.nio.file.Path;
import java.nio.file.Paths;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class FileController {

    private final Path uploadDir = Paths.get("uploads");
    
    @PostMapping("/files")
    public ResponseEntity<String> fileUpload(){
        return ResponseEntity.ok("Hello there");
    }




    @GetMapping("/files")
    public String display(){

        System.out.println(uploadDir);
        return "File get api is working";
    }

}
