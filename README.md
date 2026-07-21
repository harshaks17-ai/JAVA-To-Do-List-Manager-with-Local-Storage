# 📝 TaskFlow – To-Do List Manager

TaskFlow is a desktop-based To-Do List Manager developed using **Java Swing**. It provides an intuitive and modern graphical user interface that helps users efficiently organize and manage their daily tasks. The application supports task creation, editing, deletion, completion tracking, searching, filtering, and local file storage to ensure that tasks are retained even after the application is closed.

---

## 🚀 Features

- ✅ Add new tasks
- ✏️ Edit existing tasks
- 🗑️ Delete tasks
- ✔️ Mark tasks as completed
- 🔍 Search tasks by title
- 📂 Filter tasks by category
- ⚡ Set task priority (High, Medium, Low)
- 📅 Assign due dates
- 📊 Dashboard with task statistics
  - Total Tasks
  - Pending Tasks
  - Completed Tasks
  - Overdue Tasks
- 💾 Local file storage for persistent data
- 🎨 Modern and user-friendly Java Swing interface

---

## 🛠️ Technologies Used

- Java 17
- Java Swing
- Object-Oriented Programming (OOP)
- Collections Framework
- File Handling
- MVC-inspired Project Structure

---

## 📁 Project Structure

```
TaskFlow
│
├── src
│   ├── main
│   │   └── Main.java
│   │
│   ├── model
│   │   ├── Task.java
│   │   ├── TaskPriority.java
│   │   ├── TaskCategory.java
│   │   └── TaskStatus.java
│   │
│   ├── repository
│   │   └── FileTaskRepository.java
│   │
│   ├── service
│   │   └── TaskService.java
│   │
│   ├── ui
│   │   ├── MainFrame.java
│   │   ├── AddTaskDialog.java
│   │   ├── EditTaskDialog.java
│   │   ├── DashboardCard.java
│   │   ├── TaskTableModel.java
│   │   ├── TaskTableRenderer.java
│   │   └── Theme.java
│   │
│   └── utility
│       └── InputValidator.java
│
├── data
│
└── README.md
```

---

## ⚙️ Installation

### Clone the Repository

```bash
git clone https://github.com/yourusername/TaskFlow.git
```

### Navigate to the Project

```bash
cd TaskFlow
```

### Compile

```bash
javac -d bin src/main/Main.java src/model/*.java src/service/*.java src/repository/*.java src/ui/*.java src/utility/*.java
```

### Run

```bash
java -cp bin main.Main
```

---

## 📸 Application Features

- Modern dashboard
- Interactive task table
- Search functionality
- Category filtering
- Priority management
- Due date management
- Status tracking
- Local data persistence

---

## 📊 Dashboard

The dashboard displays:

- Total Tasks
- Pending Tasks
- Completed Tasks
- Overdue Tasks

These statistics update automatically whenever tasks are modified.

---

## 💾 Data Storage

TaskFlow uses local file storage to save all task information. Every modification is automatically stored, allowing users to continue where they left off after restarting the application.

---

## 🎯 Future Enhancements

- User Authentication
- Dark Mode
- Notifications & Reminders
- Calendar View
- Drag-and-Drop Task Management
- Export Tasks to PDF/Excel
- Cloud Synchronization
- Multiple User Profiles

---

## 👨‍💻 Author

**Harsha K S**

Computer Science & Engineering  
Dayananda Sagar Academy of Technology and Management (DSATM)


---

## 📄 License

This project is developed for educational and learning purposes. Feel free to use and modify it for academic projects.