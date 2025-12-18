package org.example.model;

import org.example.exception.InvalidChoiceCodeException;

/**
 * Перечень возможных действий пользователя в консольном меню.
 */
public enum ChoiceType {
    SHOW_ALL("1"),
    ADD("2"),
    DELETE("3"),
    SAVE_TO_FILE("4"),
    EXIT("0");

    private final String code;

    ChoiceType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    /**
     * Преобразование введённого пользователем кода в тип действия.
     */
    public static ChoiceType fromCode(String code) {
        for (ChoiceType type : values()) {
            if (type.code.equals(code)) {
                return type;
            }
        }
        throw new InvalidChoiceCodeException("Неизвестная команда: " + code + ". Попробуйте снова.");
    }
}




