package org.example.exception;

/**
 * Выбрасывается при удалении контакта по email, которого нет в хранилище.
 */
public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String message) {
        super(message);
    }
}




