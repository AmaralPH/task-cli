package org.example.commands;

import org.example.tasks.TaskRepository;

public class MarkInProgressCommand implements Command {
    TaskRepository taskRepository;
    public MarkInProgressCommand(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public void execute(String args) {
        taskRepository.markInProgress(Integer.parseInt(args));
    }
}
