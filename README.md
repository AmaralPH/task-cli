# Task Tracker CLI 🚀

This project is a practical implementation of the [Task Tracker](https://roadmap.sh/projects/task-tracker) challenge from the **roadmap.sh** projects gallery.

It was developed to practice core Java skills, design patterns, and file-based data persistence without the use of external frameworks.

---
## 🚀 Features

- **Add** new tasks with automatic ID generation.
- **Update** task descriptions and status.
- **Delete** tasks.
- **List** all tasks or filter by status (`todo`, `in-progress`, `done`).
- **Persistence**: All data is saved in a local `tasks.json` file without using external libraries (like Jackson or Gson).

---

## 🛠️ Prerequisites

- **Java Development Kit (JDK) 17** or higher.
- **Terminal/Command Prompt** (PowerShell, Bash, or CMD).

---

## 📥 How to Run

### 1. Clone the repository
git clone [https://github.com/AmaralPH/task-cli.git](https://github.com/AmaralPH/task-cli.git)
cd task-cli

### 2. Compile the project
Navigate to the source folder and compile the classes:

javac org/example/Main.java org/example/commands/*.java org/example/tasks/*.java org/example/utils/*.java

### 3. Run the application
Run the Main class using its fully qualified name:

java org.example.Main

---

## 💻 Commands

| Command | Description |
|---|---|
| `add <description>` | Add a new task |
| `update <id> <new description>` | Update the description of an existing task |
| `delete <id>` | Delete a task |
| `mark-in-progress <id>` | Mark a task as in-progress |
| `mark-done <id>` | Mark a task as done |
| `list` | List all tasks |
| `list done` | List tasks with status `done` |
| `list todo` | List tasks with status `todo` |
| `list in-progress` | List tasks with status `in-progress` |

---

### 🏗️ Architecture
The project follows several software engineering best practices:

Command Pattern: Encapsulates requests as objects, allowing for easy extension of new CLI commands.

Repository Pattern: Centralizes data access logic and manual JSON serialization/parsing.

Clean Code: Meaningful naming, small methods, and separation of concerns.