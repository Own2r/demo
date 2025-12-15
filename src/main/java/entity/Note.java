package com.example.demo.entity;

import jakarta.persistence.*; // Використовуємо jakarta для Spring Boot 3+

// Клас сутності має бути позначений анотацією @Entity [cite: 38]
@Entity
@Table(name = "notes")
public class Note {

    @Id // Позначає первинний ключ [cite: 38]
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String content;

    public Note() {}

    // Геттери та Сеттери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}