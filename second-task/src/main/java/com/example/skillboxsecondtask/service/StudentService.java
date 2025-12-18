package com.example.skillboxsecondtask.service;

import com.example.skillboxsecondtask.event.StudentCreatedEvent;
import com.example.skillboxsecondtask.event.StudentDeletedEvent;
import com.example.skillboxsecondtask.model.Student;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Сервис для управления студентами в памяти приложения.
 */
@Service
public class StudentService {

    private final Map<Long, Student> students = new LinkedHashMap<>();
    private final AtomicLong idSequence = new AtomicLong(1);
    private final ApplicationEventPublisher eventPublisher;

    public StudentService(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    /**
     * Создать нового студента.
     */
    public Student createStudent(String firstName, String lastName, int age) {
        Long id = idSequence.getAndIncrement();
        Student student = new Student(id, firstName, lastName, age);
        students.put(id, student);

        eventPublisher.publishEvent(new StudentCreatedEvent(student));

        return student;
    }

    /**
     * Удалить студента по идентификатору.
     *
     * @return true, если студент был найден и удалён
     */
    public boolean deleteById(Long id) {
        Student removed = students.remove(id);
        if (removed != null) {
            eventPublisher.publishEvent(new StudentDeletedEvent(id));
            return true;
        }
        return false;
    }

    /**
     * Полностью очистить список студентов.
     * Для каждого удалённого студента генерируется событие удаления.
     */
    public void clearAll() {
        List<Long> ids = new ArrayList<>(students.keySet());
        students.clear();
        ids.forEach(id -> eventPublisher.publishEvent(new StudentDeletedEvent(id)));
    }

    /**
     * Получить всех студентов.
     */
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }
}



