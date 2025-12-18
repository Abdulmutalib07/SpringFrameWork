package org.example.exception;

/**
 * Ошибка при чтении файла с контактами.
 */
public class ReadFileException extends RuntimeException {

    public ReadFileException(String message) {
        super(message);
    }

    public ReadFileException(String message, Throwable cause) {
        super(message, cause);
    }
}




