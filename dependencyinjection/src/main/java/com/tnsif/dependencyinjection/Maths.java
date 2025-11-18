package com.tnsif.dependencyinjection;

import org.springframework.stereotype.Component;

@Component
public class Maths {

    public int getMarks() {
        return 95;
    }

    public void display() {
        System.out.println("Maths subject information displayed.");
    }
}
