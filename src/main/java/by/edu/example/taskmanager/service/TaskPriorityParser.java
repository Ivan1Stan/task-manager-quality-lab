package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Разбирает строковое представление приоритета задачи в перечисление {@link TaskPriority}.
 * <p>
 * При некорректном значении выбрасывает {@link InvalidTaskPriorityException},
 * сохраняя исходную {@link IllegalArgumentException} в качестве причины.
 */
@Component
public class TaskPriorityParser {

    /**
     * Преобразует строку в приоритет задачи.
     *
     * @param rawValue исходная строка (может быть {@code null})
     * @return соответствующий приоритет или {@code null}, если входная строка {@code null}
     * @throws InvalidTaskPriorityException если строка не соответствует ни одному приоритету
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
    }
}













//package by.edu.example.taskmanager.service;
//
//import by.edu.example.taskmanager.model.TaskPriority;
//import org.springframework.stereotype.Component;
//
//// НАМЕРЕННО ИСПОРЧЕННЫЙ УЧЕБНЫЙ ФРАГМЕНТ. Исправить по отчётам анализаторов.
//@Component
//public class TaskPriorityParser {
//    public TaskPriority parse(String rawValue) {
//        if (rawValue == null) return null;
//        try {
//            return TaskPriority.valueOf(rawValue.trim().toUpperCase());
//        } catch (IllegalArgumentException ex) {
//            // намеренно пустой catch: исходная причина теряется
//        }
//        return TaskPriority.NORMAL;
//    }
//}
