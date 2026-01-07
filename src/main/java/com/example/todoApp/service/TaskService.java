package com.example.todoApp.service;
/* Questa rappresenta il "Service Layer" dell'applicazione.
   Risiede la logica applicativa legata alla gestione dei task.
*/


import com.example.todoApp.model.Task;
import com.example.todoApp.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;



@Service
public class TaskService {

// Iniettiamo automaticamente il reposirory per accedere ai dati
    @Autowired
    private TaskRepository taskRepository;

// Resituisce la lista dei Task completi nel database

    public List<Task> getAllTask() {
        return taskRepository.findAll();
    }
/* Restituisce un Task specifico cercandolo per ID
   @param id --> l'ID del Task
   @return un Optional che può contenere il Task, oppure essere vuoto se non trova nulla.
*/
// Restituisce un task tramite l'id
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

/* Salva un Task o aggiorna uno esistente
   @param task --> l'oggetto Task da salvare
   @return il Task salvato nel database (incluso l'ID generato autmaticamente)
*/
// Salva un nuovo task
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }
// Aggiorna un nuovo task
public Optional<Task> updateTask(Long id, Task updatedTask) {
    return taskRepository.findById(id).map(existingTask -> {
        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setCompleted(updatedTask.isCompleted());
        existingTask.setUpdatedAt(LocalDateTime.now());  // aggiorna data
        return taskRepository.save(existingTask);
    });
}


    // Elimina un Task tramite il suo ID
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

// Restituisce tutti i Task che non sono completi
    public List<Task> getIncompleteTask() {
        return taskRepository.findByCompletedFalse();
    }

// Restituisce tutti i Task completi
    public List<Task> getCompletedTask () {
        return taskRepository.findByCompletedTrue();
    }

/* Inverte lo stato del task
   se completed == false -->, diventa true
   se completed == true -->, diventa false
*/
public void toggleTaskCompletion(Long id) {
    taskRepository.findById(id).ifPresent(task -> {
        task.setCompleted(!task.isCompleted()); // inverte lo stato
        task.setUpdatedAt(LocalDateTime.now()); // aggiorna la data di modifica
        taskRepository.save(task);
    });
}

}
