package com.vaibh.journalApp.controller;

import com.vaibh.journalApp.config.SecurityConfig;
import com.vaibh.journalApp.dto.JournalEntryRequest;
import com.vaibh.journalApp.entity.JournalEntry;
import com.vaibh.journalApp.service.JournalEntryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(JournalEntryController.class)
@Import(SecurityConfig.class)
class JournalEntryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JournalEntryService journalEntryService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllEntries_ShouldReturnListOfEntries() throws Exception {
        // Given
        List<JournalEntry> entries = Arrays.asList(
                createTestJournalEntry("1", "Test Title 1", "Test Content 1"),
                createTestJournalEntry("2", "Test Title 2", "Test Content 2")
        );
        when(journalEntryService.getAllEntries()).thenReturn(entries);

        // When & Then
        mockMvc.perform(get("/api/journal"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    @Test
    void createEntry_WithValidRequest_ShouldCreateEntry() throws Exception {
        // Given
        JournalEntryRequest request = JournalEntryRequest.builder()
                .title("New Entry")
                .content("New Content")
                .mood("Happy")
                .weather("Sunny")
                .build();

        JournalEntry savedEntry = createTestJournalEntry("1", "New Entry", "New Content");
        when(journalEntryService.createEntry(any(JournalEntry.class))).thenReturn(savedEntry);

        // When & Then
        mockMvc.perform(post("/api/journal")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.title").value("New Entry"));
    }

    @Test
    void getEntryById_WithValidId_ShouldReturnEntry() throws Exception {
        // Given
        String id = "1";
        JournalEntry entry = createTestJournalEntry(id, "Test Title", "Test Content");
        when(journalEntryService.getEntryById(id)).thenReturn(Optional.of(entry));

        // When & Then
        mockMvc.perform(get("/api/journal/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value(id));
    }

    @Test
    void getEntryById_WithInvalidId_ShouldReturnNotFound() throws Exception {
        // Given
        String id = "999";
        when(journalEntryService.getEntryById(id)).thenReturn(Optional.empty());

        // When & Then
        mockMvc.perform(get("/api/journal/{id}", id))
                .andExpect(status().isNotFound());
    }

    private JournalEntry createTestJournalEntry(String id, String title, String content) {
        return JournalEntry.builder()
                .id(id)
                .title(title)
                .content(content)
                .date(LocalDateTime.now())
                .mood("Happy")
                .weather("Sunny")
                .build();
    }
}
