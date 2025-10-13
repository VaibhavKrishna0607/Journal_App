package com.example.learnspring.note;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class NoteService {
    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public Note create(Note note) {
        note.setId(null);
        note.setCreatedAt(Instant.now());
        return noteRepository.save(note);
    }

    public List<Note> findAll() {
        return noteRepository.findAll();
    }

    public Note findById(Long id) {
        return noteRepository.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
    }

    public Note update(Long id, Note input) {
        Note existing = findById(id);
        existing.setTitle(input.getTitle());
        existing.setContent(input.getContent());
        return noteRepository.save(existing);
    }

    public void delete(Long id) {
        noteRepository.deleteById(id);
    }
}




