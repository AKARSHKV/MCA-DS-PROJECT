package com.digitalbox.memorybox;

import com.digitalbox.memorybox.model.Memory;
import com.digitalbox.memorybox.model.User;
import com.digitalbox.memorybox.repository.MemoryRepository;
import com.digitalbox.memorybox.repository.UserRepository;
import com.digitalbox.memorybox.service.EncryptionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MemoryboxApplication {

    public static void main(String[] args) {
        SpringApplication.run(MemoryboxApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, 
                                   MemoryRepository memoryRepository,
                                   EncryptionService encryptionService) {
        return args -> {
            // Find your user (CHANGE THIS EMAIL TO YOUR ACTUAL LOGIN EMAIL)
            User student = userRepository.findByEmail("persist@test.com").orElse(null);

            if (student != null) {
                // 1. DELETE the old broken memories so we don't get duplicates
                memoryRepository.deleteAll(memoryRepository.findByUser(student));
                
                // 2. ADD 15 new ENCRYPTED memories
                String[][] dummyData = {
                    {"Math Notes", "NOTE", "Chapter 5: Integration and Derivatives."},
                    {"Physics Formula", "NOTE", "F = ma, E = mc^2"},
                    {"WiFi Password", "PASSWORD", "HomeWiFi@2024"},
                    {"Netflix Password", "PASSWORD", "Netflix&Chill99"},
                    {"My Photo 1", "PHOTO", "photo1.jpg"},
                    {"My Photo 2", "PHOTO", "photo2.jpg"},
                    {"Java Code Snippet", "NOTE", "public static void main(String[] args)"},
                    {"DBMS Exam Date", "NOTE", "Exam is on 15th November 2024."},
                    {"Instagram", "PASSWORD", "Insta@123"},
                    {"Gmail", "PASSWORD", "Gmail#Secure!"},
                    {"Operating System", "NOTE", "Deadlock prevention techniques."},
                    {"Data Structures", "NOTE", "Binary Search Tree is O(log n)."},
                    {"My Photo 3", "PHOTO", "photo3.jpg"},
                    {"Bank PIN", "PASSWORD", "9988"},
                    {"Project Deadline", "NOTE", "Submit DS project before 20th."}
                };

                for (String[] data : dummyData) {
                    Memory memory = new Memory();
                    memory.setTitle(data[0]);
                    memory.setType(data[1]);
                    
                    // Encrypt the content before saving!
                    memory.setContent(encryptionService.encrypt(data[2])); 
                    
                    memory.setUser(student);
                    memoryRepository.save(memory);
                }
                System.out.println("✅ Successfully replaced and encrypted 15 memories!");
            }
        };
    }
}