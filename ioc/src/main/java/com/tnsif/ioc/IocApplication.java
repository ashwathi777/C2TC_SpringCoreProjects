package com.tnsif.ioc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.tnsif.ioc")
public class IocApplication {

    public static void main(String[] args) {
        @SuppressWarnings("resource")
		ApplicationContext context =
                new AnnotationConfigApplicationContext(IocApplication.class);

        Phone phone = context.getBean(Samsung.class);
        phone.call();
        phone.message();

        Jio jio = context.getBean(Jio.class);
        jio.network();
    }
}
