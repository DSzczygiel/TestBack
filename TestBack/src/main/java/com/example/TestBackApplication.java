package com.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TestBackApplication {
    public static void main(String[] args) {
        SpringApplication.run(TestBackApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(PersonRepository personRepository) {
        return args -> {
            if (personRepository.count() == 0) {
                personRepository.save(new Person("Jan", "Kowalski", "jan.kowalski@example.com", "123456789", "ul. Kwiatowa 1, Warszawa", "90010112345", "M", "Polska"));
                personRepository.save(new Person("Anna", "Nowak", "anna.nowak@example.com", "987654321", "ul. Słoneczna 2, Kraków", "85050554321", "K", "Polska"));
                personRepository.save(new Person("Piotr", "Wiśniewski", "piotr.wisniewski@example.com", "555666777", "ul. Leśna 3, Gdańsk", "92020267890", "M", "Polska"));
                personRepository.save(new Person("Maria", "Wójcik", "maria.wojcik@example.com", "444333222", "ul. Polna 4, Poznań", "88080811223", "K", "Polska"));
                personRepository.save(new Person("Tomasz", "Kamiński", "tomasz.kaminski@example.com", "111222333", "ul. Ogrodowa 5, Wrocław", "93030333445", "M", "Polska"));
            }
        };
    }
}
