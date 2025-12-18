package com.example.skillboxsecondtask.event;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Событие удаления студента.
 */
@Getter
@RequiredArgsConstructor
public class StudentDeletedEvent {

    private final Long studentId;
}



