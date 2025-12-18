package org.example.processor;

import org.example.exception.ReadFileException;
import org.example.exception.UserAlreadyExistsException;
import org.example.model.User;
import org.example.service.FileReader;
import org.example.service.UserService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;

/**
 * Отдельный бин для инициализации контактов из файла по умолчанию.
 * Активируется только при профиле "init".
 */
@Component
@Profile("init")
public class DefaultContactsInitializer {

    private final FileReader fileReader;
    private final UserService userService;

    public DefaultContactsInitializer(FileReader fileReader, UserService userService) {
        this.fileReader = fileReader;
        this.userService = userService;
    }

    @PostConstruct
    public void initContacts() {
        try {
            List<User> users = fileReader.readUsers();
            for (User user : users) {
                try {
                    userService.addUser(user);
                } catch (UserAlreadyExistsException e) {
                    // Сообщаем и продолжаем инициализацию остальных контактов
                    System.out.println(e.getMessage());
                }
            }
            if (!users.isEmpty()) {
                System.out.println("Контакты по умолчанию загружены. Всего контактов: "
                        + userService.getAllUsers().size());
            }
        } catch (ReadFileException e) {
            System.out.println("Ошибка инициализации контактов по умолчанию: " + e.getMessage());
        }
    }
}




