package com.vaibh.journalApp.controller;

import com.vaibh.journalApp.dto.ApiResponse;
import com.vaibh.journalApp.dto.JournalEntryRequest;
import com.vaibh.journalApp.entity.JournalEntry;
import com.vaibh.journalApp.exception.ResourceNotFoundException;
import com.vaibh.journalApp.service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/journal")
@CrossOrigin(origins = "*")
public class JournalEntryController {
    
    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<JournalEntry>>> getAllEntries() {
        List<JournalEntry> entries = journalEntryService.getAllEntries();
        return ResponseEntity.ok(ApiResponse.success("Journal entries retrieved successfully", entries));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<JournalEntry>> getEntryById(@PathVariable String id) {
        Optional<JournalEntry> entry = journalEntryService.getEntryById(id);
        if (entry.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success("Journal entry retrieved successfully", entry.get()));
        } else {
            throw new ResourceNotFoundException("JournalEntry", "id", id);
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<JournalEntry>> createEntry(@Valid @RequestBody JournalEntryRequest request) {
        JournalEntry entry = JournalEntry.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .mood(request.getMood())
                .weather(request.getWeather())
                .build();
        
        JournalEntry savedEntry = journalEntryService.createEntry(entry);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Journal entry created successfully", savedEntry));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<JournalEntry>> updateEntry(
            @PathVariable String id, 
            @Valid @RequestBody JournalEntryRequest request) {
        JournalEntry entry = JournalEntry.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .mood(request.getMood())
                .weather(request.getWeather())
                .build();
        
        Optional<JournalEntry> updatedEntry = journalEntryService.updateEntry(id, entry);
        if (updatedEntry.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success("Journal entry updated successfully", updatedEntry.get()));
        } else {
            throw new ResourceNotFoundException("JournalEntry", "id", id);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteEntry(@PathVariable String id) {
        boolean deleted = journalEntryService.deleteEntry(id);
        if (deleted) {
            return ResponseEntity.ok(ApiResponse.success("Journal entry deleted successfully", "Entry with id " + id + " has been deleted"));
        } else {
            throw new ResourceNotFoundException("JournalEntry", "id", id);
        }
    }

    @GetMapping("/search/title")
    public ResponseEntity<ApiResponse<List<JournalEntry>>> getEntriesByTitle(@RequestParam String title) {
        List<JournalEntry> entries = journalEntryService.getEntriesByTitle(title);
        return ResponseEntity.ok(ApiResponse.success("Journal entries found", entries));
    }

    @GetMapping("/search/mood")
    public ResponseEntity<ApiResponse<List<JournalEntry>>> getEntriesByMood(@RequestParam String mood) {
        List<JournalEntry> entries = journalEntryService.getEntriesByMood(mood);
        return ResponseEntity.ok(ApiResponse.success("Journal entries found", entries));
    }

    @GetMapping("/search/date-range")
    public ResponseEntity<ApiResponse<List<JournalEntry>>> getEntriesByDateRange(
            @RequestParam LocalDateTime start,
            @RequestParam LocalDateTime end) {
        List<JournalEntry> entries = journalEntryService.getEntriesByDateRange(start, end);
        return ResponseEntity.ok(ApiResponse.success("Journal entries found", entries));
    }
}
