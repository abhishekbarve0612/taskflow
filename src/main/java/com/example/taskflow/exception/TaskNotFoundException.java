package com.example.taskflow.exception;

public class TaskNotFoundException extends ResourceNotFoundException {

    public TaskNotFoundException(Long id) {
        super("The task with id " + id + " was not found");
    }
}
