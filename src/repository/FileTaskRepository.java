package repository;

import model.Task;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileTaskRepository {

    private static final String FILE_PATH = "data/tasks.dat";

    public void saveTasks(List<Task> tasks) {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {

            output.writeObject(tasks);

        } catch (IOException e) {

            System.out.println("Error saving tasks: " + e.getMessage());

        }

    }

    @SuppressWarnings("unchecked")
    public List<Task> loadTasks() {

        File file = new File(FILE_PATH);

        if (!file.exists()) {

            return new ArrayList<>();

        }

        try (ObjectInputStream input =
                     new ObjectInputStream(new FileInputStream(FILE_PATH))) {

            return (List<Task>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Error loading tasks: " + e.getMessage());

            return new ArrayList<>();

        }

    }

}