package com.tnsif.dependencyinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    @Autowired
    private Maths maths;  // Dependency Injection

    public void show() {
        System.out.println("Student Information:");
        maths.display();
        System.out.println("Maths Marks: " + maths.getMarks());
    }
}
