# Task Tracking CLI

A lightweight command-line task management application built with **Java**. It lets users create, view, update, and delete tasks, while storing task data locally in a plain-text file.

## Features

- **Create tasks** with a name and an initial status.
- **View tasks** saved in the local task file.
- **Update tasks** by name:
  - Change the task name.
  - Change the task status.
  - Refresh the task's date.
- **Delete tasks** by name.
- **Automatic task IDs** assigned incrementally when tasks are created.
- **Local file storage** using Java NIO, so task data persists between application runs.

## Task Statuses

Each task can have one of the following statuses:

| Status | Meaning |
|---|---|
| `STARTED` | The task has been started. |
| `INPROGRESS` | The task is currently in progress. |
| `DONE` | The task has been completed. |

## Tech Stack

- **Java**
- **Java NIO** (`Files`, `Path`, `StandardOpenOption`) for file operations
- **Java Collections** (`List`, `ArrayList`) for handling task records
- **Java Time API** (`LocalDate`) for task dates
- **Enums** for representing task statuses
- **Scanner** for command-line input

No external libraries or database server are required.

## Project Structure

```text
TaskTracking/
├── src/
│   ├── App.java
│   ├── tasks/
│   │   ├── TaskMthods.java
│   │   └── TaskStatus.java
│   └── tasks.txt
├── bin/                  # Compiled .class files
└── README.md
```

> `TaskMthods` is the class name used in the source code.

## Getting Started

### Prerequisites

- JDK 17 or later.
- A terminal or command prompt.

### Compile

Run these commands from the project root directory:

```bash
javac -d bin src/App.java src/tasks/TaskMthods.java src/tasks/TaskStatus.java
```

### Run

```bash
java -cp bin App
```

The application uses a file named `tasks.txt` in the **current working directory**. If the file does not exist, it attempts to create it automatically.

> Run the application from the project root if you want its data file to be created there. The `src/tasks.txt` file included in the repository is sample data; it is not automatically loaded when running from the project root.

## Usage

When the application starts, it displays the available operations:

```text
Task App Enter Method:
1.Create  2.Read  3.Update  4.Delete
```

Choose an operation by entering its number.

### 1. Create a task

Enter a task name, then select a status:

```text
Task name:
Prepare Java project

Choose a status:
1.DONE
2.INPROGRESS
3.STARTED
```

The application assigns an ID and records the current date.

### 2. Read tasks

Displays all task records currently stored in `tasks.txt`.

### 3. Update a task

Enter the existing task name, then provide a new name and/or status. Press Enter at the name prompt to keep the current name.

### 4. Delete a task

Enter the task name to remove its record from the file.

## Data Storage Format

Tasks are stored as pipe-separated values, with one task per line:

```text
id|name|status|date
```

Example:

```text
1|Prepare Java project|INPROGRESS|2026-12-22
2|Review Java collections|DONE|2026-12-22
```

The date is stored in `YYYY-MM-DD` format.

## Implementation Notes

- Task records are stored locally in a text file rather than in a relational database.
- The current implementation identifies tasks for update and deletion by **task name**.
- The task ID is generated from the last record in the file.
- The task date is set when a task is created and refreshed when it is updated.

## Current Limitations

- Task names must be unique in practice when using name-based update and delete operations; duplicate names can cause the first matching record to be selected.
- The `|` character is reserved as the field separator and is rejected in task names by the create/update input flow.
- The application is a single-operation CLI: it exits after completing the selected operation.
- There is no database integration, graphical interface, or automated test suite included in the current source.

## License

No license is currently specified. Add a `LICENSE` file if you intend to distribute the project under an open-source license.
