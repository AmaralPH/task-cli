package org.example;

import org.example.commands.*;
import org.example.tasks.TaskRepository;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskRepository taskRepository = new TaskRepository();

        Map<String, Command> commands = new HashMap<>();
        commands.put("add", new AddTaskCommand(taskRepository));
        commands.put("list", new ListTasksCommand(taskRepository));
        commands.put("delete", new DeleteTaskCommand(taskRepository));
        commands.put("mark-in-progress", new MarkInProgressCommand(taskRepository));
        commands.put("mark-done", new MarkDoneCommand(taskRepository));
        commands.put("update", new UpdateTaskCommand(taskRepository));

        while (true) {
            System.out.print("task-cli > ");
            String input = scanner.nextLine();

            String[] parts = input.split(" ", 2);
            String commandName = parts[0];
            String argument = (parts.length > 1) ? parts[1] : "";

            Command cmd = commands.get(commandName);

            if (cmd != null) {
                cmd.execute(argument);
            }
        }
    }
}