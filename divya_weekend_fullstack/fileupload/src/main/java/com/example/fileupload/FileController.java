package com.example.fileupload;

import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class FileController {


    @Value("${app.name}")
    private String appname;

    @GetMapping("/")
    public String sayHello(){
        return appname;
    }


    @PostMapping("/file")
    public String fileUpload(@RequestParam("pdf") MultipartFile[] files) throws IOException{


        String uploadPath ="C:/spring-uploads/";

        File directory = new File( uploadPath );


        if(!directory.exists()){

            directory.mkdirs();
        }

    
        for(MultipartFile file : files){

            String filename = file.getOriginalFilename();
            File destination = new File(directory, filename);
            file.transferTo(destination);
        }

    

        return files.length + "Files uploaded succesfully" ;
    }
    
}
