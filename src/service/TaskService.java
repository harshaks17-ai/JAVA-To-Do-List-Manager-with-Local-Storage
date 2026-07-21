package service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.Task;
import model.TaskCategory;
import model.TaskPriority;
import model.TaskStatus;
import repository.FileTaskRepository;

public class TaskService {

    private List<Task> taskList;
    private FileTaskRepository repository;

    public TaskService() {
        repository = new FileTaskRepository();
        taskList = repository.loadTasks();
    }

    public List<Task> getAllTasks() {
        return taskList;
    }

    public void addTask(Task task) {
        task.setTaskId(generateTaskId());
        task.setCreatedDate(LocalDate.now());
        task.setStatus(TaskStatus.PENDING);

        taskList.add(task);
        repository.saveTasks(taskList);
    }

    public boolean deleteTask(int taskId) {

        boolean removed = taskList.removeIf(task ->
                task.getTaskId() == taskId);

        if (removed) {
            repository.saveTasks(taskList);
        }

        return removed;
    }

    public Task findTaskById(int taskId) {

        for (Task task : taskList) {

            if (task.getTaskId() == taskId) {
                return task;
            }

        }

        return null;
    }

    public boolean updateTask(Task updatedTask) {

        for (int i = 0; i < taskList.size(); i++) {

            if (taskList.get(i).getTaskId() == updatedTask.getTaskId()) {

                taskList.set(i, updatedTask);

                repository.saveTasks(taskList);

                return true;
            }

        }

        return false;
    }

    public boolean markTaskCompleted(int taskId) {

        Task task = findTaskById(taskId);

        if (task == null) {
            return false;
        }

        task.setStatus(TaskStatus.COMPLETED);
        task.setCompletedDate(LocalDate.now());

        repository.saveTasks(taskList);

        return true;
    }

    public List<Task> getPendingTasks() {

        List<Task> pendingTasks = new ArrayList<>();

        for (Task task : taskList) {

            if (task.getStatus() == TaskStatus.PENDING) {

                pendingTasks.add(task);

            }

        }

        return pendingTasks;
    }

    public List<Task> getCompletedTasks() {

        List<Task> completedTasks = new ArrayList<>();

        for (Task task : taskList) {

            if (task.getStatus() == TaskStatus.COMPLETED) {

                completedTasks.add(task);

            }

        }

        return completedTasks;
    }

    public void sortByDueDate() {

        taskList.sort(Comparator.comparing(Task::getDueDate));

        repository.saveTasks(taskList);
    }

    private int generateTaskId() {

        int maxId = 0;

        for (Task task : taskList) {

            if (task.getTaskId() > maxId) {

                maxId = task.getTaskId();

            }

        }

        return maxId + 1;
    }
    
    public List<Task> searchTasks(String keyword) {

    List<Task> result = new ArrayList<>();

    if (keyword == null || keyword.trim().isEmpty()) {
        return taskList;
    }

    keyword = keyword.toLowerCase();

    for (Task task : taskList) {

        if (task.getTitle().toLowerCase().contains(keyword) ||
            task.getDescription().toLowerCase().contains(keyword)) {

            result.add(task);

        }

    }

    return result;

}
public List<Task> filterByCategory(TaskCategory category) {

    if (category == null) {
        return taskList;
    }

    List<Task> result = new ArrayList<>();

    for (Task task : taskList) {

        if (task.getCategory() == category) {

            result.add(task);

        }

    }

    return result;

}
public List<Task> filterByPriority(TaskPriority priority) {

    if (priority == null) {
        return taskList;
    }

    List<Task> result = new ArrayList<>();

    for (Task task : taskList) {

        if (task.getPriority() == priority) {

            result.add(task);

        }

    }

    return result;

} 
public List<Task> getOverdueTasks() {

    List<Task> result = new ArrayList<>();

    for (Task task : taskList) {

        if (task.getStatus() != TaskStatus.COMPLETED &&
                task.getDueDate().isBefore(LocalDate.now())) {

            result.add(task);

        }

    }

    return result;

}
public int getTotalTasks() {

    return taskList.size();

}
public int getPendingCount() {

    return getPendingTasks().size();

}
public int getCompletedCount() {

    return getCompletedTasks().size();

}
public int getOverdueCount() {

    return getOverdueTasks().size();

}
}