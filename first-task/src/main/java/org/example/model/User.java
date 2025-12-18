package org.example.model;

import org.example.exception.UserParseException;

import java.util.Objects;

/**
 * Модель контакта пользователя.
 * Поля:
 * - fullName — Ф. И. О.
 * - phoneNumber — номер телефона
 * - email — адрес электронной почты (уникальный идентификатор контакта)
 */
public class User {

    private String fullName;
    private String phoneNumber;
    private String email;

    public User() {
    }

    public User(String fullName, String phoneNumber, String email) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Форматирует контакт для отображения в консоли.
     * Пример: "Иванов Иван Иванович | +890999999 | someEmail@example.example"
     */
    public String toDisplayString() {
        return fullName + " | " + phoneNumber + " | " + email;
    }

    /**
     * Формат для сохранения в файл / чтения из файла:
     * "Ф. И. О;номер телефона;адрес электронной почты"
     */
    public String toFileLine() {
        return fullName + ";" + phoneNumber + ";" + email;
    }

    /**
     * Разбор строки пользователя в формате
     * "Ф. И. О;номер телефона;адрес электронной почты".
     */
    public static User fromInput(String line) {
        if (line == null) {
            throw new UserParseException("Введена пустая строка");
        }
        String[] parts = line.split(";");
        if (parts.length != 3) {
            throw new UserParseException("Ожидается формат: Ф. И. О.; номер телефона; адрес электронной почты");
        }

        String fullName = parts[0].trim();
        String phone = parts[1].trim();
        String email = parts[2].trim();

        if (fullName.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            throw new UserParseException("Все поля (Ф. И. О., номер телефона, email) должны быть заполнены");
        }

        // Простая валидация email, без строгих регулярок
        if (!email.contains("@") || email.startsWith("@") || email.endsWith("@")) {
            throw new UserParseException("Некорректный формат email: " + email);
        }

        return new User(fullName, phone, email);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(email, user.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public String toString() {
        return toDisplayString();
    }
}




