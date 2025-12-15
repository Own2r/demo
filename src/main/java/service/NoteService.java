package com.example.demo.service;

import com.example.demo.entity.Note;
import com.example.demo.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    @Autowired
    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    // ... (методи CRUD, які викликають noteRepository.save, findAll, findById, deleteById)

    // Приклад методу save:
    public Note save(Note note) {
        return noteRepository.save(note);
    }

    // ... (додайте решту методів з попередньої відповіді)
}