package com.example.serviceclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ServiceClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceClientApplication.class, args);
    }

    @org.springframework.context.annotation.Bean
    org.springframework.boot.CommandLineRunner initialiserHb(
            com.example.serviceclient.repositories.ClientRepository clientRepository) {
        return args -> {
            clientRepository.save(new com.example.serviceclient.entities.Client(null, "Client 1", 20f));
            clientRepository.save(new com.example.serviceclient.entities.Client(null, "Client 2", 25f));
            clientRepository.save(new com.example.serviceclient.entities.Client(null, "Client 3", 30f));
        };
    }
}
