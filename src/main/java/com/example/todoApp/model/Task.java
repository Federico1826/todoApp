package com.example.todoApp.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity             // Segnala ad Hibernate che questa classe è una tabella del DB.
@Table(name = "tasks")  // Nome della Tabella nel DB.

public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID auto-incrementato
    private Long id;

    @Column (nullable = false, length = 100)
    private String title;

    @Column (nullable = false, length = 255)
    private String description;

    @Column (nullable = false)
    private boolean completed = false; //false = non completata, true = completata

    private LocalDateTime createdAt; // data creazione
    private LocalDateTime updateAt; //  data ultima modifca

    //Costruttori

    public Task() {} // Costruttore vuoto richesto da Hibernate per creare oggeti nel DB
        public Task(String title, String description) {
            this.title = title;
            this.description = description;
            this.completed = false;
            this.createdAt = LocalDateTime.now();
            this.updateAt = LocalDateTime.now();

        }

    // Getter -- Setter

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }
    public void setUpdatedAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    @PrePersist
    /* Viene eseguito automaticamente da Hibernate, prima che l'entità venga salvata
       per la prima volta nel database.
       Si impostano i timestamp iniziali.
    */
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updateAt = LocalDateTime.now();
    }
    /* Viene eseguito prima dell'aggiornamento dell'entità.
       Aggiorna la data dell'ultima modifica.
    */
    @PreUpdate
    protected void onUpdate() {
        this.updateAt = LocalDateTime.now();
    }
}
