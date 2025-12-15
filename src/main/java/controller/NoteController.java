package com.example.demo.controller;

import com.example.demo.entity.Note;
import com.example.demo.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // Для @GetMapping, @PostMapping і т.д. [cite: 33]
import java.util.List;

@RestController
@RequestMapping("/api/notes") // Для прив'язки URL-шляху [cite: 33]
public class NoteController {

    private final NoteService noteService;

    @Autowired
    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    // C: Створення (HTTP POST)
    @PostMapping // Використовуємо @PostMapping [cite: 33]
    public ResponseEntity<Note> createNote(@RequestBody Note note) { // @RequestBody для даних із тіла запиту [cite: 34]
        Note savedNote = noteService.save(note);
        return new ResponseEntity<>(savedNote, HttpStatus.CREATED); // Повертаємо 201 Created [cite: 10]
    }

    // ... (додайте решту методів CRUD (GET, PUT, DELETE) з попередньої відповіді)
}