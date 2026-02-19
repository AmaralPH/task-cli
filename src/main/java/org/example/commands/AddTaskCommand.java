package org.example.commands;

import org.example.utils.Status;
import org.example.tasks.Task;
import org.example.tasks.TaskRepository;

import java.time.LocalDateTime;
import java.util.List;

public class AddTaskCommand implements Command {
    TaskRepository taskRepository;
    public AddTaskCommand(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public void execute(String description) {
        int id = taskRepository.generateId();
        Task newTask = new Task(id, description, Status.TODO, LocalDateTime.now(), null);

        taskRepository.add(newTask);

        System.out.println("Task added successfully (ID: " + id + ")");
    }
}
