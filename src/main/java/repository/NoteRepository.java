package com.example.demo.repository;

import com.example.demo.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Репозиторії є інтерфейсами, що наслідують JpaRepository. [cite: 36]
// Spring Data JPA автоматично генерує необхідні методи CRUD-операцій. [cite: 37]
@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    // CRUD-методи автоматично успадковані.
}