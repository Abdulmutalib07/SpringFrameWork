package org.example.service;

import org.example.exception.WriteDataException;
import org.example.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Сохранение контактов в файл, путь к которому задаётся через свойство app.file-for-save.
 */
@Service
public class FileWriter {

    private final String saveFilePath;

    public FileWriter(@Value("${app.file-for-save}") String saveFilePath) {
        this.saveFilePath = saveFilePath;
    }

    /**
     * Сохранить список контактов в файл.
     * Формат каждой строки: "Ф. И. О;номер телефона;адрес электронной почты".
     */
    public void writeUsers(List<User> users) {
        if (users == null) {
            return;
        }

        Path path = Paths.get(saveFilePath);
        try {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
        } catch (IOException e) {
            throw new WriteDataException("Не удалось создать директорию для файла: " + saveFilePath, e);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (User user : users) {
                writer.write(user.toFileLine());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new WriteDataException("Ошибка записи контактов в файл: " + e.getMessage(), e);
        }
    }
}




