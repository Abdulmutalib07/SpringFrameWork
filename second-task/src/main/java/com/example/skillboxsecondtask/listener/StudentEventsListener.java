package com.example.skillboxsecondtask.listener;

import com.example.skillboxsecondtask.event.StudentCreatedEvent;
import com.example.skillboxsecondtask.event.StudentDeletedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Слушатели событий создания и удаления студентов.
 */
@Component
public class StudentEventsListener {

    @EventListener
    public void handleStudentCreated(StudentCreatedEvent event) {
        System.out.println("Создан студент: " + event.getStudent());
    }

    @EventListener
    public void handleStudentDeleted(StudentDeletedEvent event) {
        System.out.println("Удалён студент с id: " + event.getStudentId());
    }
}



