package org.example.commands;

import org.example.tasks.TaskRepository;

public class UpdateTaskCommand implements Command {
    TaskRepository taskRepository;

    public UpdateTaskCommand(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void execute(String args) {
        String[] parts = args.split(" ", 2);
        if (parts.length < 2) {
            System.out.println("Usage: update <id> <new description>");
            return;
        }

        int id = Integer.parseInt(parts[0]);
        String newDescription = parts[1];

        boolean updated = taskRepository.update(id, newDescription);

        if (updated) {
            System.out.println("Task " + id + " updated successfully.");
        } else {
            System.out.println("Task " + id + " not found.");
        }
    }
}
