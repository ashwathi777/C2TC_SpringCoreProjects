package com.tnsif.ioc;

import org.springframework.stereotype.Component;

@Component
public class Jio {
    public void network() {
        System.out.println("Connected to Jio 5G Network...");
    }
}
