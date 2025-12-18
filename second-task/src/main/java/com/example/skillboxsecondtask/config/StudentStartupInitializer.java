package com.example.skillboxsecondtask.config;

import com.example.skillboxsecondtask.service.StudentService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Инициализация списка студентов при старте приложения.
 * Поведение управляется свойством app.create-students-on-startup.
 */
@Configuration
public class StudentStartupInitializer {

    @Value("${app.create-students-on-startup:true}")
    private boolean createOnStartup;

    @Bean
    public ApplicationRunner studentsInitializer(StudentService studentService) {
        return args -> {
            if (!createOnStartup) {
                return;
            }

            studentService.createStudent("Иван", "Иванов", 20);
            studentService.createStudent("Пётр", "Петров", 22);
            studentService.createStudent("Мария", "Сидорова", 19);

            System.out.println("Стартовая инициализация студентов выполнена.");
        };
    }
}



