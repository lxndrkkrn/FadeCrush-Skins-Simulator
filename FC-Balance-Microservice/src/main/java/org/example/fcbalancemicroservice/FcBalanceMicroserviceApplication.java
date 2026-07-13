package org.example.fcbalancemicroservice;

import org.example.exceptions.handler.GlobalExceptionHandler;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import(GlobalExceptionHandler.class)

public class FcBalanceMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FcBalanceMicroserviceApplication.class, args);
    }

}
 