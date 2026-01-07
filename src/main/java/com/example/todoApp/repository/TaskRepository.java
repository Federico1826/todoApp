package com.example.todoApp.repository;


import com.example.todoApp.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
/* Questa interfaccia rappresenta il layer di accesso ai dati (Repository).
   Estendendo JPARepository, ereditiamo automaticamente tutti i metodi CRUD per la nostra entità task.
*/

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Trova tutti i task completi
    List<Task> findByCompletedTrue();

    // Trova tutti i task non completi
    List<Task> findByCompletedFalse();

    // Trova tutti i task che contengono una parola nel titolo (ricerca case-insensitive)
    List<Task> findByTitleContainingIgnoreCase(String keyword);

    // Trova tutti i task filtrati per stato (completato / non completato)
    List<Task> findByCompleted(boolean completed);
}