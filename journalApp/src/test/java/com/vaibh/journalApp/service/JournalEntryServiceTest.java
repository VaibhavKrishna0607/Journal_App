package com.vaibh.journalApp.service;

import com.vaibh.journalApp.entity.JournalEntry;
import com.vaibh.journalApp.repository.JournalEntryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JournalEntryServiceTest {

    @Mock
    private JournalEntryRepository journalEntryRepository;

    @InjectMocks
    private JournalEntryService journalEntryService;

    private JournalEntry testEntry;

    @BeforeEach
    void setUp() {
        testEntry = JournalEntry.builder()
                .id("1")
                .title("Test Title")
                .content("Test Content")
                .date(LocalDateTime.now())
                .mood("Happy")
                .weather("Sunny")
                .build();
    }

    @Test
    void getAllEntries_ShouldReturnAllEntries() {
        // Given
        List<JournalEntry> entries = Arrays.asList(testEntry);
        when(journalEntryRepository.findAll()).thenReturn(entries);

        // When
        List<JournalEntry> result = journalEntryService.getAllEntries();

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test Title", result.get(0).getTitle());
        verify(journalEntryRepository).findAll();
    }

    @Test
    void getEntryById_WithValidId_ShouldReturnEntry() {
        // Given
        when(journalEntryRepository.findById("1")).thenReturn(Optional.of(testEntry));

        // When
        Optional<JournalEntry> result = journalEntryService.getEntryById("1");

        // Then
        assertTrue(result.isPresent());
        assertEquals("Test Title", result.get().getTitle());
        verify(journalEntryRepository).findById("1");
    }

    @Test
    void createEntry_ShouldSaveAndReturnEntry() {
        // Given
        when(journalEntryRepository.save(any(JournalEntry.class))).thenReturn(testEntry);

        // When
        JournalEntry result = journalEntryService.createEntry(testEntry);

        // Then
        assertNotNull(result);
        assertEquals("Test Title", result.getTitle());
        assertNotNull(result.getDate());
        verify(journalEntryRepository).save(any(JournalEntry.class));
    }

    @Test
    void updateEntry_WithValidId_ShouldUpdateAndReturnEntry() {
        // Given
        when(journalEntryRepository.existsById("1")).thenReturn(true);
        when(journalEntryRepository.save(any(JournalEntry.class))).thenReturn(testEntry);

        // When
        Optional<JournalEntry> result = journalEntryService.updateEntry("1", testEntry);

        // Then
        assertTrue(result.isPresent());
        assertEquals("Test Title", result.get().getTitle());
        verify(journalEntryRepository).existsById("1");
        verify(journalEntryRepository).save(any(JournalEntry.class));
    }

    @Test
    void deleteEntry_WithValidId_ShouldReturnTrue() {
        // Given
        when(journalEntryRepository.existsById("1")).thenReturn(true);

        // When
        boolean result = journalEntryService.deleteEntry("1");

        // Then
        assertTrue(result);
        verify(journalEntryRepository).existsById("1");
        verify(journalEntryRepository).deleteById("1");
    }

    @Test
    void deleteEntry_WithInvalidId_ShouldReturnFalse() {
        // Given
        when(journalEntryRepository.existsById("999")).thenReturn(false);

        // When
        boolean result = journalEntryService.deleteEntry("999");

        // Then
        assertFalse(result);
        verify(journalEntryRepository).existsById("999");
        verify(journalEntryRepository, never()).deleteById(anyString());
    }
}
