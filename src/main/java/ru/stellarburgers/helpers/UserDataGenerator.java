package ru.stellarburgers.helpers;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Random;

@Data
@AllArgsConstructor
public class UserDataGenerator {
    private static final Random random = new Random();
    private static final String[] NAMES = {"Иван", "Петр", "Сергей", "Анна", "Мария", "Елена", "Дмитрий", "Ольга"};
    private static final String[] SURNAMES = {"Иванов", "Петров", "Сидоров", "Смирнов", "Кузнецов"};
    private static final String[] EMAIL_DOMAINS = {"yandex.ru", "ya.ru", "gmail.com", "mail.ru"};
    private static final String[] EMAIL_PREFIXES = {"test", "user", "customer", "ru/stellarburgers"};
    private static final String ALLOWED_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public static String generateName() {
        String name = NAMES[random.nextInt(NAMES.length)];
        String surname = SURNAMES[random.nextInt(SURNAMES.length)];
        return name + " " + surname + random.nextInt(1000);
    }

    public static String generateEmail() {
        String prefix = EMAIL_PREFIXES[random.nextInt(EMAIL_PREFIXES.length)];
        String domain = EMAIL_DOMAINS[random.nextInt(EMAIL_DOMAINS.length)];
        long timestamp = System.currentTimeMillis();
        return prefix + "_" + timestamp + "@" + domain;
    }

    public static String generateValidPassword() {
        int length = 6 + random.nextInt(10);
        return generateRandomString(length);
    }

    public static String generateInvalidPassword() {
        int length = 1 + random.nextInt(4);
        return generateRandomString(length);
    }

    private static String generateRandomString(int length) {
        StringBuilder result = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            result.append(ALLOWED_CHARS.charAt(random.nextInt(ALLOWED_CHARS.length())));
        }
        return result.toString();
    }
}