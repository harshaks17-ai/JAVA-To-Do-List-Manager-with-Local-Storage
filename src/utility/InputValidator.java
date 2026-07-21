package utility;

import java.time.LocalDate;

public class InputValidator {

    public static boolean isValidTitle(String title) {

        return title != null && !title.trim().isEmpty();

    }

    public static boolean isValidDescription(String description) {

        return description != null;

    }

    public static boolean isValidDueDate(LocalDate dueDate) {

        if (dueDate == null) {

            return false;

        }

        return !dueDate.isBefore(LocalDate.now());

    }

    public static boolean isValidId(int id) {

        return id > 0;

    }

}