package com.primerproyecto.primerproyecto;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@EntityScan("com.primerproyecto.primerproyecto.entity")
@EnableJpaRepositories("com.primerproyecto.primerproyecto.repository")
public class PrimerProyectoApplication {

    public static void main(String[] args) {
        SpringApplication.run(PrimerProyectoApplication.class, args);
    }
    /*
    @Bean
    CommandLineRunner generateHash(){ 
        return args -> {
            PasswordEncoder encoder = new BCryptPasswordEncoder();
            String raw = "2312";
            String newHash = encoder.encode(raw);
            System.out.println("Nuevo hash para 2312: " + newHash);
        };
    }
 */
}