package com.tnsif.springannotations.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.tnsif.springannotations.service.Vehicle;

@Component
public class Showroom {

    @Autowired
    @Qualifier("bike")   // choose "bike" or "car"
    private Vehicle vehicle;

    public void display() {
        vehicle.start();
    }
}

