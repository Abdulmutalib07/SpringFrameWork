package org.example.service;

import org.example.exception.UserAlreadyExistsException;
import org.example.exception.UserNotFoundException;
import org.example.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Сервис для работы с контактами пользователя.
 * Хранит данные в памяти (в Map, где ключ — email).
 */
@Service
public class UserService {

    private final Map<String, User> storage = new LinkedHashMap<>();

    /**
     * Получить список всех контактов.
     */
    public synchronized List<User> getAllUsers() {
        return new ArrayList<>(storage.values());
    }

    /**
     * Добавить новый контакт.
     *
     * @throws UserAlreadyExistsException если контакт с таким email уже существует
     */
    public synchronized void addUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("Пользователь не может быть null");
        }
        String email = user.getEmail();
        if (storage.containsKey(email)) {
            throw new UserAlreadyExistsException("Контакт с email " + email + " уже существует");
        }
        storage.put(email, user);
    }

    /**
     * Удалить контакт по email.
     *
     * @throws UserNotFoundException если контакт с указанным email не найден
     */
    public synchronized void deleteByEmail(String email) {
        if (!storage.containsKey(email)) {
            throw new UserNotFoundException("Контакт с email " + email + " не найден");
        }
        storage.remove(email);
    }

    /**
     * Добавить несколько контактов (используется при инициализации из файла).
     * Дубликаты по email пропускаются.
     */
    public synchronized void addUsersSilently(List<User> users) {
        if (users == null) {
            return;
        }
        for (User user : users) {
            if (user == null || user.getEmail() == null) {
                continue;
            }
            if (!storage.containsKey(user.getEmail())) {
                storage.put(user.getEmail(), user);
            }
        }
    }

    public synchronized boolean isEmpty() {
        return storage.isEmpty();
    }
}




