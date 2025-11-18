package com.tnsif.springiocdi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.tnsif.springiocdi")
public class SpringiocdiApplication {

    public static void main(String[] args) {

        @SuppressWarnings("resource")
		ApplicationContext context =
                new AnnotationConfigApplicationContext(SpringiocdiApplication.class);

        Car car = context.getBean(Car.class);
        car.drive();
    }
}
