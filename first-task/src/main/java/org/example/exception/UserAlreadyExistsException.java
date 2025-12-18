package org.example.exception;

/**
 * Выбрасывается при попытке добавить контакт с уже существующим email.
 */
public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String message) {
        super(message);
    }
}




