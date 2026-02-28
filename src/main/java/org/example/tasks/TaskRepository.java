package org.example.tasks;

import org.example.utils.Status;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskRepository {
    private List<Task> tasks;
    private String filePath = "tasks.json";

    public TaskRepository() {
        this.tasks = getJsonData();
    }

    public void add(Task newTask) {
        tasks.add(newTask);
        save();
    }

    public List<Task> list() {
        return tasks;
    }

    public List<Task> listDone() {
        return tasks.stream()
                .filter(task -> task.getStatus() == Status.DONE)
                .collect(Collectors.toList());
    }

    public List<Task> listInProgress() {
        return tasks.stream()
                .filter(task -> task.getStatus() == Status.IN_PROGRESS)
                .collect(Collectors.toList());
    }

    public List<Task> listTodo() {
        return tasks.stream()
                .filter(task -> task.getStatus() == Status.TODO)
                .collect(Collectors.toList());
    }

    public void delete(int id) {
        tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .ifPresent(task -> tasks.remove(task));
        save();
    };

    public void markInProgress(int id) {
        tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .ifPresent(task -> task.setStatus(Status.IN_PROGRESS));
        save();
    }

    public void markDone(int id) {
        tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .ifPresent(task -> task.setStatus(Status.DONE));
        save();
    }

    public boolean update(int id, String newDescription) {
        Task task = tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);

        if (task == null) return false;

        task.setDescription(newDescription);
        task.setUpdatedAt(LocalDateTime.now());
        save();
        return true;
    }


    private void save() {
        StringBuilder json = new StringBuilder("[\n");

        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            json.append("  {")
                    .append("\"id\": ").append(task.getId()).append(", ")
                    .append("\"description\": ").append(task.getDescription()).append(", ")
                    .append("\"status\": \"").append(task.getStatus()).append("\", ")
                    .append("\"createdAt\": \"").append(task.getCreatedAt()).append("\", ")
                    .append("\"updatedAt\": \"").append(task.getUpdatedAt()).append("\"")
                    .append("}");

            if (i < tasks.size() -1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("]");

        try {
            Files.writeString(Paths.get(filePath), json.toString());
        } catch(Exception e) {
            System.err.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }

    public int generateId() {
        int maxId = 0;
        for(Task task : tasks) {
            if(task.getId() > maxId) {
                maxId = task.getId();
            }
        }
        return maxId + 1;
    }

    public List<Task> getJsonData() {
        List<Task> loadedTasks = new ArrayList<>();

        try {
            Path path = Paths.get(filePath);
            if (!Files.exists(path)) {
                return loadedTasks;
            }

            List<String> lines = Files.readAllLines(path);
            for (String line : lines) {
                line = line.trim();
                if (line.startsWith("{")) {
                    line = line.substring(1, line.length() - 2);
                    loadedTasks.add(parseTaskLine(line));
                }
            }

        } catch (Exception e) {
            System.err.println("Erro ao carregar dados: " + e.getMessage());
        }

        return loadedTasks;
    }

    private Task parseTaskLine(String content) {
        String[] fields = content.split(", \"");

        int id = Integer.parseInt(extractValue(fields[0]));
        String description = extractValue(fields[1]);
        Status status = Status.valueOf(extractValue(fields[2]));
        LocalDateTime createdAt = LocalDateTime.parse(extractValue(fields[3]));
        String updatedAtStr = extractValue(fields[4]);

        LocalDateTime updatedAt = null;
        if (!updatedAtStr.equalsIgnoreCase("null") && !updatedAtStr.isEmpty()) {
            updatedAt = LocalDateTime.parse(updatedAtStr);
        }

        return new Task(id, description, status, createdAt, updatedAt);
    }

    private String extractValue(String field) {
        return field.substring(field.indexOf(":") + 1)
                .replace("\"", "")
                .trim();
    }
}
