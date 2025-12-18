package org.example.service;

import org.example.exception.ReadFileException;
import org.example.exception.UserParseException;
import org.example.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Чтение контактов из файла-ресурса по умолчанию (default-contacts.txt).
 */
@Service
public class FileReader {

    private final String defaultContactsPath;

    public FileReader(@Value("${app.default-contacts-path}") String defaultContactsPath) {
        this.defaultContactsPath = defaultContactsPath;
    }

    /**
     * Считать контакты из файла, заданного свойством app.default-contacts-path.
     */
    public List<User> readUsers() {
        String path = normalizePath(defaultContactsPath);
        ClassPathResource resource = new ClassPathResource(path);

        if (!resource.exists()) {
            throw new ReadFileException("Файл с контактами по умолчанию не найден: " + defaultContactsPath);
        }

        List<User> result = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                try {
                    result.add(User.fromInput(line));
                } catch (UserParseException e) {
                    // Строка некорректна — выводим сообщение и пропускаем
                    System.out.println("Строка в файле пропущена из-за ошибки: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            throw new ReadFileException("Ошибка чтения файла с контактами: " + e.getMessage(), e);
        }

        return result;
    }

    private String normalizePath(String raw) {
        if (raw == null || raw.isEmpty()) {
            return "default-contacts.txt";
        }
        String trimmed = raw.trim();
        if (trimmed.startsWith("/")) {
            return trimmed.substring(1);
        }
        return trimmed;
    }
}




