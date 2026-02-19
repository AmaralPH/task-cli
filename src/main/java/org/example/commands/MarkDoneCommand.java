package org.example.commands;

import org.example.tasks.TaskRepository;

public class MarkDoneCommand implements Command {
    private TaskRepository taskRepository;

    public MarkDoneCommand(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public void execute(String args) {
        taskRepository.markDone(Integer.parseInt(args));
    }
}
