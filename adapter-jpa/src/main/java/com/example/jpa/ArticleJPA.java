package com.example.jpa;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "articles")
public class ArticleJPA {

    @Id
    public String id;

    @Column(name = "uid", nullable = false)
    public String uid;

    @Column(nullable = false)
    public String title;

    @Column(columnDefinition = "TEXT")
    public String description;

    @Column(name = "createdAt", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    public ArticleJPA() {}

    public ArticleJPA(String title, String description) {
        this.title = title;
        this.description = description;
    }

    @PrePersist
    private void onPersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        if (this.uid == null) {
            this.uid = this.id;
        }
    }
}