package com.example.taskflow.service;

import com.example.taskflow.exception.TaskNotFoundException;
import com.example.taskflow.model.Task;
import com.example.taskflow.repository.TaskRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAll() {
        return repository.findAll();
    }

    public Task getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Task with id {} not found", id);
                    return new TaskNotFoundException(id);
                });
    }

    public Task create(String title) {
        log.info("Creating task with title {}", title);
        Task task = new Task(title, false);
        log.debug("Saved task id {}", task.getId());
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

    public Task markDone(Long id) {
        Task task = getById(id);
        task.setDone(true);
        return repository.save(task);
    }

    public Map<String, Long> stats() {
        List<Task> tasks = getAll();

        Long open = 0L;
        Long closed = 0L;
        for (Task task : tasks) {
            if (task.isDone())
                open++;
            else
                closed++;
        }

        return Map.of("open", open, "closed", closed);
    }
}
