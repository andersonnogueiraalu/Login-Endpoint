package com.example.auth;

import com.example.auth.model.User;
import com.example.auth.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthApplication.class, args);
    }

    @Bean
    CommandLineRunner seedDatabase(UserService userService) {
        return args -> {
            userService.createUser("usuario@exemplo.com", "senha123");
            System.out.println("Usuário de teste criado: usuario@exemplo.com / senha123");
        };
    }
}
