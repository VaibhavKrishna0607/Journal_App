package com.vaibh.journalApp.repository;

import com.vaibh.journalApp.entity.JournalEntry;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JournalEntryRepository extends MongoRepository<JournalEntry, String> {
    List<JournalEntry> findByTitleContainingIgnoreCase(String title);
    List<JournalEntry> findByMood(String mood);
    List<JournalEntry> findByDateBetween(java.time.LocalDateTime start, java.time.LocalDateTime end);
    Optional<JournalEntry> findByTitle(String title);
}
