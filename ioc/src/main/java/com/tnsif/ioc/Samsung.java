package com.tnsif.ioc;

import org.springframework.stereotype.Component;

@Component
public class Samsung implements Phone {

    @Override
    public void call() {
        System.out.println("Calling from Samsung...");
    }

    @Override
    public void message() {
        System.out.println("Messaging from Samsung...");
    }
}
