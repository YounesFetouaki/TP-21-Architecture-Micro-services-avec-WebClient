package com.example.servicecar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ServiceCarApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceCarApplication.class, args);
    }

    @org.springframework.context.annotation.Bean
    org.springframework.boot.CommandLineRunner initialiserHb(
            com.example.servicecar.repositories.CarRepository carRepository) {
        return args -> {
            carRepository.save(new com.example.servicecar.entities.Car(null, "Toyota", "Corolla", 1L));
            carRepository.save(new com.example.servicecar.entities.Car(null, "Renault", "Clio", 1L));
            carRepository.save(new com.example.servicecar.entities.Car(null, "Peugeot", "208", 2L));
        };
    }
}
