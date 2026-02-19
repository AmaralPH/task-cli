package org.example.commands;

import org.example.tasks.Task;
import org.example.tasks.TaskRepository;
import org.example.utils.Status;

import java.util.ArrayList;
import java.util.List;


public class ListTasksCommand implements Command{
    TaskRepository taskRepository;

    public ListTasksCommand(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public void execute(String args) {
        List<Task> tasks = new ArrayList<>();
        if (args.isEmpty()) {
            tasks = taskRepository.list();
        }
        if (args.toUpperCase().equals(Status.DONE.toString())) {
            tasks = taskRepository.listDone();
        }
        if (args.toUpperCase().replace("-", "")
                .equals(Status.IN_PROGRESS.toString().replace("_", ""))) {
            tasks = taskRepository.listInProgress();
        }
        if (args.toUpperCase().equals(Status.TODO.toString())) {
            tasks = taskRepository.listTodo();
        }

        for (Task task : tasks) {
            System.out.println(task);
        }
    }
}
