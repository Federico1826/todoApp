package com.example.todoApp.controller;


import com.example.todoApp.model.Task;
import com.example.todoApp.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/*  Controller dedicato alla gestione delle pagine HTML (View Layer).
    Usa thymelef per mostrare le pagine all'utente.
*/
@Controller
public class ViewController {

    @Autowired
    private TaskService taskService;

/*  Mostra la lista dei task esistenti */
    @GetMapping("/tasks")
    public String viewTask (Model model) {
        model.addAttribute("tasks",taskService.getAllTask()); // Lista di tutti i task
        return "tasks"; // Nome del file html
    }

/*  Gestisce l'invio del form per aggiungere un nuovo task */
    @GetMapping("/tasks/new")

    public String showCreateTaskForm(Model model) {
        model.addAttribute("newTask", new Task());
        return "createTask"; // Mostra il form di creazioe task
    }

/*  Salva il nuovo task e reinderizza alla lista dei task */
    @PostMapping("/tasks/new")
    public String addTask(@ModelAttribute("newTask") Task task, RedirectAttributes redirectAttributes) {
//  RedirectAttributes serve per passare messaggi o dati solo dopo un redirect.
            taskService.saveTask(task);
//  👇 Aggiunge un messaggio temporaneo dopo il redirect
            redirectAttributes.addFlashAttribute("successMessage",
                    "✅ Task aggiunto con successo!");
//  addFlashAttribute() rende disponibile successMessage nel template task.html
            return "redirect:/tasks"; // Dopo il salvataggio ricarica la pagina
    }


/*  Elimina un task selezionato */
    @PostMapping("/tasks/delete/{id}")
    public String deleteTask(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        taskService.deleteTask(id);
        redirectAttributes.addFlashAttribute("successMessage",
                "\uD83D\uDDD1\uFE0F ✅ Task eliminato con successo!");
        return "redirect:/tasks"; // Dopo l'eliminazione torna alla lista
    }

/*  Segna un task come completo o incompleto */
    @GetMapping("/tasks/toggle/{id}")
    public String toggleTask(@PathVariable Long id, RedirectAttributes redirectAttributes){
        taskService.toggleTaskCompletion(id);
        redirectAttributes.addFlashAttribute("successMessage",
                "\uD83D\uDD01 Stato del task aggiornato!");
        return "redirect:/tasks";
    }

/*  Mostra solo i task completi */
    @GetMapping("/tasks/completed")
    public String viewCompletedTask(Model model) {
        model.addAttribute("tasks", taskService.getCompletedTask());
//  🔢 Conta anche qui, per mostrare i badge aggiornati
        model.addAttribute("incompleteCount", taskService.getIncompleteTask().size());
        model.addAttribute("completedCount", taskService.getCompletedTask().size());
        return "completedTasks";
    }

/*  Mostra i task non completi */
    @GetMapping("/tasks/incompleted")
    public String viewIncompletedTask(Model model ) {
        model.addAttribute("tasks", taskService.getIncompleteTask());
//  🔢 Conta quanti task sono incompleti e quanti completi
        model.addAttribute("incompleteCount",taskService.getIncompleteTask().size());
        model.addAttribute("completedCount", taskService.getCompletedTask().size());
        return "tasks";
    }
}


///* Mostra la homepage con la lista di tutti i task. */
//
//    @GetMapping("/")
//    public String home (Model model) {
//        model.addAttribute("task", taskService.getAllTask());
//        return "index"; // Cerca templates/ index.html
//    }