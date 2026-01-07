package com.example.todoApp;

import com.example.todoApp.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TodoAppApplication {
	@Autowired
	private TaskRepository taskRepository;

//	@PostConstruct
//	public void init() {
//		taskRepository.save(new Task("Finire Progetto","Integrazione Front-End"));
//		taskRepository.save(new Task("Finire Corso Javascript", "Utilizzare Javascript"));
//		System.out.println("Tutti i Task:");
//		taskRepository.findAll().forEach(task -> System.out.println(task.getTitle()));
//	}

	public static void main(String[] args) {
		SpringApplication.run(TodoAppApplication.class, args);
	}

}
