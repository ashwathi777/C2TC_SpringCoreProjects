package com.tnsif.springannotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.tnsif.springannotations.consumer.Showroom;

@Configuration
@ComponentScan("com.tnsif.springannotations")
public class SpringannotationsApplication {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
		ApplicationContext context = new AnnotationConfigApplicationContext(SpringannotationsApplication.class);

        Showroom showroom = context.getBean(Showroom.class);
        showroom.display();
    }
}
