package com.tnsif.springiocdi;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Car {

    private final Engine engine;

    public Car(@Qualifier("dieselEngine") Engine engine) {  // choose implementation
        this.engine = engine;
    }

    public void drive() {
        System.out.println("Car is ready to drive...");
        engine.start();
    }
}
