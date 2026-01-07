package com.example.todoApp.controller;
/* Questa classe gestisce tutte le richieste HTTP relative ai task.
   Nel modello MVC è il "controller" ovvero il punto di contatto tra front-end (o Postman) e il
   backend (Servei + Repository).
   @RestController
   Comunica a SpringBoot di gestire automaticamente:
   - la conversione da/verso JSON;
   - le risposte HTTP.
*/

import com.example.todoApp.model.Task;
import com.example.todoApp.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/task") // Tutte le richieste iniziano con /api/task

public class TaskController {
// Iniettiamo il Service per accedere alla logica di Business

    @Autowired
    private TaskService taskService;

/*  [GET] Restituisce tutti i task nel database
    URL: GET http://localhost8080/api/task
*/
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTask();
    }

/*  [GET] Restituisce un singolo task per ID
    URL: GET http://localhost8080/api/task{id}
*/
    @GetMapping("/{id}")
    public Optional<Task> getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

/* [POST] Crea un nuovo Task
   URL: POST http://localhost8080/api/task
   Corpo JSON
   {
       title: "Nuovo task",
       description: "Descrizione task",
       completed: "false"
   }
*/
    @PostMapping
    public Task createNewTask(@RequestBody Task task) {
        return taskService.saveTask(task);

    }

/* [PUT] Aggiorna un Task esistente tramite l'id
   URL: PUT http://localhost8080/api/task/{id}
*/
@PutMapping("/{id}")
public ResponseEntity<Task> updateTask(
        @PathVariable Long id,
        @RequestBody Task updatedTask) {

    // Chiama il service per aggiornare il task
    Optional<Task> updated = taskService.updateTask(id, updatedTask);

    // Se il task è stato trovato e aggiornato, restituiscilo con status 200 (OK)
    if (updated.isPresent()) {
        return ResponseEntity.ok(updated.get());
    }
    // Se il task non esiste, restituisci 404 (Not Found)
    else {
        return ResponseEntity.notFound().build();
    }
}


    /* DELETE Cancella un Task esistente tramite l'id
   URL: DELETE http://localhost8080/api/task/{id}
*/
    @DeleteMapping("/{id}")
    public void  deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

/* [GET] Restituisce tutti i Task non completati
   URL GET: http://localhost8080/api/task/incomplete
*/
    @GetMapping("/incomplete")
    public List<Task> getIncompleteTask() {
        return taskService.getIncompleteTask();
    }

/* [GET] Restituisce tutti i Task completati
   URL GET: http://localhost8080/api/task/incomplete
*/
    @GetMapping("/complete")
    public List<Task> getCompletedTask () {
        return taskService.getCompletedTask();
    }
}
