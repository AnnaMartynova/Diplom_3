package ru.stellarburgers.helpers;

import java.util.Random;

public class UserDataGenerator {
    private static final Random random = new Random();

    public static String generateName() {
        String[] names = {"Иван", "Петр", "Сергей", "Анна", "Мария", "Елена", "Дмитрий", "Ольга"};
        String[] surnames = {"Иванов", "Петров", "Сидоров", "Смирнов", "Кузнецов"};

        String name = names[random.nextInt(names.length)];
        String surname = surnames[random.nextInt(surnames.length)];

        return name + " " + surname + random.nextInt(1000);
    }

    public static String generateEmail() {
        String[] domains = {"yandex.ru", "ya.ru", "gmail.com", "mail.ru"};
        String[] prefixes = {"test", "user", "customer", "stellarburgers"};

        String prefix = prefixes[random.nextInt(prefixes.length)];
        String domain = domains[random.nextInt(domains.length)];
        long timestamp = System.currentTimeMillis();

        return prefix + "_" + timestamp + "@" + domain;
    }

    public static String generateValidPassword() {
        int length = 6 + random.nextInt(10); // от 6 до 15 символов
        return generateRandomString(length);
    }

    public static String generateInvalidPassword() {
        int length = 1 + random.nextInt(4); // от 1 до 5 символов
        return generateRandomString(length);
    }

    public static String generateMinValidPassword() {
        return generateRandomString(6);
    }

    private static String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < length; i++) {
            result.append(chars.charAt(random.nextInt(chars.length())));
        }

        return result.toString();
    }

    public static TestUser generateTestUser() {
        String name = generateName();
        String email = generateEmail();
        String password = generateValidPassword();

        return new TestUser(name, email, password);
    }

    public static class TestUser {
        private final String name;
        private final String email;
        private final String password;

        public TestUser(String name, String email, String password) {
            this.name = name;
            this.email = email;
            this.password = password;
        }

        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getPassword() { return password; }
    }
}
