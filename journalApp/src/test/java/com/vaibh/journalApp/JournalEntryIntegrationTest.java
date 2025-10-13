package com.vaibh.journalApp;

import com.vaibh.journalApp.dto.JournalEntryRequest;
import com.vaibh.journalApp.entity.JournalEntry;
import com.vaibh.journalApp.repository.JournalEntryRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureWebMvc
@ActiveProfiles("test")
class JournalEntryIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        journalEntryRepository.deleteAll();
    }

    @Test
    void createAndRetrieveJournalEntry_ShouldWork() throws Exception {
        // Given
        JournalEntryRequest request = JournalEntryRequest.builder()
                .title("Integration Test Entry")
                .content("This is a test entry for integration testing")
                .mood("Excited")
                .weather("Clear")
                .build();

        // When - Create entry
        String response = mockMvc.perform(post("/api/journal")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.title").value("Integration Test Entry"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        // Extract ID from response for further testing
        String id = extractIdFromResponse(response);

        // When - Retrieve entry
        mockMvc.perform(get("/api/journal/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.title").value("Integration Test Entry"))
                .andExpect(jsonPath("$.data.content").value("This is a test entry for integration testing"));

        // When - Get all entries
        mockMvc.perform(get("/api/journal"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").value(1));
    }

    @Test
    void updateJournalEntry_ShouldWork() throws Exception {
        // Given - Create initial entry
        JournalEntry initialEntry = JournalEntry.builder()
                .title("Original Title")
                .content("Original Content")
                .mood("Happy")
                .weather("Sunny")
                .build();
        
        JournalEntry savedEntry = journalEntryRepository.save(initialEntry);

        // Given - Update request
        JournalEntryRequest updateRequest = JournalEntryRequest.builder()
                .title("Updated Title")
                .content("Updated Content")
                .mood("Excited")
                .weather("Cloudy")
                .build();

        // When - Update entry
        mockMvc.perform(put("/api/journal/{id}", savedEntry.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.title").value("Updated Title"))
                .andExpect(jsonPath("$.data.content").value("Updated Content"));
    }

    @Test
    void deleteJournalEntry_ShouldWork() throws Exception {
        // Given - Create entry
        JournalEntry entry = JournalEntry.builder()
                .title("To Be Deleted")
                .content("This entry will be deleted")
                .mood("Sad")
                .weather("Rainy")
                .build();
        
        JournalEntry savedEntry = journalEntryRepository.save(entry);

        // When - Delete entry
        mockMvc.perform(delete("/api/journal/{id}", savedEntry.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        // When - Try to retrieve deleted entry
        mockMvc.perform(get("/api/journal/{id}", savedEntry.getId()))
                .andExpect(status().isNotFound());
    }

    private String extractIdFromResponse(String response) {
        try {
            return objectMapper.readTree(response)
                    .get("data")
                    .get("id")
                    .asText();
        } catch (Exception e) {
            throw new RuntimeException("Failed to extract ID from response", e);
        }
    }
}
