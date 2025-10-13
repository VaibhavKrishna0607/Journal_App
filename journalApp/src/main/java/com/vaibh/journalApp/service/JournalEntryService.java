package com.vaibh.journalApp.service;

import com.vaibh.journalApp.entity.JournalEntry;
import com.vaibh.journalApp.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {
    
    @Autowired
    private JournalEntryRepository journalEntryRepository;
    
    public List<JournalEntry> getAllEntries() {
        return journalEntryRepository.findAll();
    }
    
    public Optional<JournalEntry> getEntryById(String id) {
        return journalEntryRepository.findById(id);
    }
    
    public JournalEntry createEntry(JournalEntry journalEntry) {
        journalEntry.setDate(LocalDateTime.now());
        return journalEntryRepository.save(journalEntry);
    }
    
    public Optional<JournalEntry> updateEntry(String id, JournalEntry journalEntry) {
        if (journalEntryRepository.existsById(id)) {
            journalEntry.setId(id);
            return Optional.of(journalEntryRepository.save(journalEntry));
        }
        return Optional.empty();
    }
    
    public boolean deleteEntry(String id) {
        if (journalEntryRepository.existsById(id)) {
            journalEntryRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public List<JournalEntry> getEntriesByTitle(String title) {
        return journalEntryRepository.findByTitleContainingIgnoreCase(title);
    }
    
    public List<JournalEntry> getEntriesByMood(String mood) {
        return journalEntryRepository.findByMood(mood);
    }
    
    public List<JournalEntry> getEntriesByDateRange(LocalDateTime start, LocalDateTime end) {
        return journalEntryRepository.findByDateBetween(start, end);
    }
}
