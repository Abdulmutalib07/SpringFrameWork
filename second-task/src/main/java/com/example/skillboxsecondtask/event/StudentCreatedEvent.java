package com.example.skillboxsecondtask.event;

import com.example.skillboxsecondtask.model.Student;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Событие создания студента.
 */
@Getter
@RequiredArgsConstructor
public class StudentCreatedEvent {

    private final Student student;
}


