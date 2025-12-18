package org.example.exception;

/**
 * Ошибка при сохранении контактов в файл.
 */
public class WriteDataException extends RuntimeException {

    public WriteDataException(String message) {
        super(message);
    }

    public WriteDataException(String message, Throwable cause) {
        super(message, cause);
    }
}




