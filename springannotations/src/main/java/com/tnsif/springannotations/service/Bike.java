package com.tnsif.springannotations.service;

import org.springframework.stereotype.Component;

@Component
public class Bike implements Vehicle {
    @Override
    public void start() {
        System.out.println("Bike engine started 🏍");
    }
}
