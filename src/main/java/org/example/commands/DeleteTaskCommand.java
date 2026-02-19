package org.example.commands;

import org.example.tasks.TaskRepository;

public class DeleteTaskCommand implements Command {
    private TaskRepository taskRepository;

    public DeleteTaskCommand(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public void execute(String args) {
        int id = Integer.parseInt(args);
        taskRepository.delete(id);
    }
}
