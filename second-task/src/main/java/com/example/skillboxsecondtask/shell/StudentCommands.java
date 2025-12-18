package com.example.skillboxsecondtask.shell;

import com.example.skillboxsecondtask.model.Student;
import com.example.skillboxsecondtask.service.StudentService;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Команды Spring Shell для управления студентами.
 */
@ShellComponent
public class StudentCommands {

    private final StudentService studentService;

    public StudentCommands(StudentService studentService) {
        this.studentService = studentService;
    }

    @ShellMethod(value = "Показать всех студентов", key = {"list", "students", "ls"})
    public String listStudents() {
        List<Student> all = studentService.findAll();
        if (all.isEmpty()) {
            return "Список студентов пуст.";
        }
        return all.stream()
                .map(Student::toString)
                .collect(Collectors.joining(System.lineSeparator()));
    }

    @ShellMethod(value = "Добавить нового студента", key = {"add", "add-student"})
    public String addStudent(
            @ShellOption(help = "Имя студента") String firstName,
            @ShellOption(help = "Фамилия студента") String lastName,
            @ShellOption(help = "Возраст студента") int age
    ) {
        Student student = studentService.createStudent(firstName, lastName, age);
        return "Студент создан: " + student;
    }

    @ShellMethod(value = "Удалить студента по идентификатору", key = {"delete", "del", "remove"})
    public String deleteStudent(@ShellOption(help = "Идентификатор студента") Long id) {
        boolean removed = studentService.deleteById(id);
        if (removed) {
            return "Студент с id " + id + " удалён.";
        } else {
            return "Студент с id " + id + " не найден.";
        }
    }

    @ShellMethod(value = "Очистить список студентов", key = {"clear", "clear-all"})
    public String clearStudents() {
        studentService.clearAll();
        return "Список студентов полностью очищен.";
    }
}



