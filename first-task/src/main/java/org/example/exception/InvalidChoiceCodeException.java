package org.example.exception;

/**
 * Выбрасывается при вводе некорректного пункта меню.
 */
public class InvalidChoiceCodeException extends RuntimeException {

    public InvalidChoiceCodeException(String message) {
        super(message);
    }
}




