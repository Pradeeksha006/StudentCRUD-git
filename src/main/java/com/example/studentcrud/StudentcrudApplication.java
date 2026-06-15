package com.example.studentcrud;


import java.awt.Desktop;
import java.net.URI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentcrudApplication {

    public static void main(String[] args) {

        SpringApplication.run(StudentcrudApplication.class, args);

        try {
            Desktop.getDesktop().browse(
                new URI("http://localhost:8091"));
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
}