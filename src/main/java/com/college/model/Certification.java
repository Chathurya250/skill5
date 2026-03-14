package com.college.model;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 201;
    private String name = "Java Programming";
    private String dateOfCompletion = "2026";

    public void displayCertification() {

        System.out.println("Certification ID: " + id);
        System.out.println("Certification Name: " + name);
        System.out.println("Completion Date: " + dateOfCompletion);

    }
}