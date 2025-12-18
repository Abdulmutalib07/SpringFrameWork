package org.example.processor;

import org.example.ApplicationInterface;
import org.example.exception.InvalidChoiceCodeException;
import org.example.exception.UserAlreadyExistsException;
import org.example.exception.UserNotFoundException;
import org.example.exception.UserParseException;
import org.example.exception.WriteDataException;
import org.example.model.ChoiceType;
import org.example.model.User;
import org.example.service.FileWriter;
import org.example.service.UserService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

/**
 * Основной консольный процессор приложения "Контакты".
 * Реализует интерфейс {@link ApplicationInterface} и обрабатывает команды пользователя.
 */
@Component
public class DefaultContactsProcessor implements ApplicationInterface {

    private final UserService userService;
    private final FileWriter fileWriter;
    private final Scanner scanner = new Scanner(System.in);

    public DefaultContactsProcessor(UserService userService, FileWriter fileWriter) {
        this.userService = userService;
        this.fileWriter = fileWriter;
    }

    @Override
    public void start() {
        System.out.println("Добро пожаловать в консольное приложение \"Контакты\".");
        boolean running = true;

        while (running) {
            printMenu();
            String choiceRaw = scanner.nextLine().trim();

            try {
                ChoiceType choice = ChoiceType.fromCode(choiceRaw);
                switch (choice) {
                    case SHOW_ALL:
                        showAllContacts();
                        break;
                    case ADD:
                        addContact();
                        break;
                    case DELETE:
                        deleteContact();
                        break;
                    case SAVE_TO_FILE:
                        saveContactsToFile();
                        break;
                    case EXIT:
                        running = false;
                        System.out.println("Выход из приложения. До свидания!");
                        break;
                    default:
                        throw new InvalidChoiceCodeException("Неизвестная команда: " + choiceRaw + ". Попробуйте снова.");
                }
            } catch (InvalidChoiceCodeException e) {
                System.out.println(e.getMessage());
            } catch (RuntimeException e) {
                // Непредвиденная ошибка — не падаем, а сообщаем пользователю
                System.out.println("Произошла ошибка: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("Выберите действие:");
        System.out.println("1 - Показать все контакты");
        System.out.println("2 - Добавить новый контакт");
        System.out.println("3 - Удалить контакт по email");
        System.out.println("4 - Сохранить контакты в файл");
        System.out.println("0 - Выход");
        System.out.print("Введите номер команды: ");
    }

    private void showAllContacts() {
        List<User> users = userService.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("Список контактов пуст.");
            return;
        }
        System.out.println("Текущие контакты:");
        for (User user : users) {
            System.out.println(user.toDisplayString());
        }
    }

    private void addContact() {
        System.out.println("Введите контакт в формате: Ф. И. О.; номер телефона; адрес электронной почты");
        String line = scanner.nextLine();
        try {
            User user = User.fromInput(line);
            userService.addUser(user);
            System.out.println("Контакт успешно добавлен.");
        } catch (UserParseException | UserAlreadyExistsException e) {
            System.out.println("Не удалось добавить контакт: " + e.getMessage());
        }
    }

    private void deleteContact() {
        System.out.print("Введите email контакта, которого нужно удалить: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) {
            System.out.println("Email не может быть пустым.");
            return;
        }
        try {
            userService.deleteByEmail(email);
            System.out.println("Контакт успешно удалён.");
        } catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void saveContactsToFile() {
        List<User> users = userService.getAllUsers();
        try {
            fileWriter.writeUsers(users);
            System.out.println("Контакты успешно сохранены в файл.");
        } catch (WriteDataException e) {
            System.out.println("Ошибка при сохранении контактов: " + e.getMessage());
        }
    }
}


