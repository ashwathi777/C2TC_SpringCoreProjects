package com.tnsif.ioc;

import org.springframework.stereotype.Component;

@Component
public class Oppo implements Phone {

    @Override
    public void call() {
        System.out.println("Calling from Oppo...");
    }

    @Override
    public void message() {
        System.out.println("Messaging from Oppo...");
    }
}
