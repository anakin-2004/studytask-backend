package de.studytasks.controller;

import de.studytasks.model.Task;
import de.studytasks.repository.TaskRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "https://studytasks-frontend.onrender.com")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @GetMapping
    public List<Task> getTasks() {
        return taskRepository.findAll(Sort.by("id"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(@RequestBody CreateTaskRequest request) {
        if (request.title() == null || request.title().isBlank() || request.dueDate() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Titel und Abgabedatum sind erforderlich."
            );
        }

        Task task = new Task(
                null,
                request.title().trim(),
                request.description(),
                request.dueDate(),
                false
        );
        return taskRepository.save(task);
    }

    public record CreateTaskRequest(String title, String description, LocalDate dueDate) {}
}