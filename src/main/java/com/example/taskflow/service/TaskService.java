package com.example.taskflow.service;

import com.example.taskflow.exception.TaskNotFoundException;
import com.example.taskflow.model.Task;
import com.example.taskflow.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAll() {
        return repository.findAll();
    }

    public  Task getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task create(String title) {
        Task task = new Task(null, title, false);
        return repository.save(task);
    }

    public Task update(Long id, String title, boolean done) {
        Task task = getById(id);
        task.setTitle(title);
        task.setDone(done);

        return repository.save(task);
    }

    public void delete(Long id) {
        getById(id);
        repository.deleteById(id);
    }
}
