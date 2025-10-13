package com.vaibh.journalApp.config;

import com.vaibh.journalApp.entity.JournalEntry;
import com.vaibh.journalApp.entity.User;
import com.vaibh.journalApp.repository.JournalEntryRepository;
import com.vaibh.journalApp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Slf4j
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Initialize sample data if database is empty
        if (journalEntryRepository.count() == 0) {
            log.info("Initializing sample journal entries...");
            
            JournalEntry entry1 = JournalEntry.builder()
                    .title("My First Entry")
                    .content("This is my first journal entry. I'm excited to start this journey!")
                    .mood("Excited")
                    .weather("Sunny")
                    .date(LocalDateTime.now().minusDays(1))
                    .build();

            JournalEntry entry2 = JournalEntry.builder()
                    .title("Learning Spring Boot")
                    .content("Today I learned about Spring Boot and how to create RESTful APIs. It's fascinating!")
                    .mood("Curious")
                    .weather("Cloudy")
                    .date(LocalDateTime.now())
                    .build();

            JournalEntry entry3 = JournalEntry.builder()
                    .title("Weekend Plans")
                    .content("Planning to work on my journal app this weekend. Looking forward to adding more features!")
                    .mood("Motivated")
                    .weather("Clear")
                    .date(LocalDateTime.now().minusHours(5))
                    .build();

            journalEntryRepository.save(entry1);
            journalEntryRepository.save(entry2);
            journalEntryRepository.save(entry3);

            log.info("Sample journal entries created successfully!");
        }

        if (userRepository.count() == 0) {
            log.info("Initializing sample users...");
            
            User adminUser = User.builder()
                    .username("admin")
                    .email("admin@journalapp.com")
                    .password(passwordEncoder.encode("admin123"))
                    .active(true)
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();

            User testUser = User.builder()
                    .username("testuser")
                    .email("test@journalapp.com")
                    .password(passwordEncoder.encode("test123"))
                    .active(true)
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();

            userRepository.save(adminUser);
            userRepository.save(testUser);

            log.info("Sample users created successfully!");
            log.info("Admin credentials: username=admin, password=admin123");
            log.info("Test user credentials: username=testuser, password=test123");
        }
    }
}
