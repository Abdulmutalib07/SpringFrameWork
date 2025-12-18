package org.example.exception;

/**
 * Ошибка парсинга введённой или прочитанной из файла строки контакта.
 */
public class UserParseException extends RuntimeException {

    public UserParseException(String message) {
        super(message);
    }

    public UserParseException(String message, Throwable cause) {
        super(message, cause);
    }
}




