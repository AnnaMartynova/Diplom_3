package ru.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import ru.base.BaseTest;
import ru.clients.UserClient;
import ru.pages.LoginPage;
import ru.pages.RegisterPage;
import ru.stellarburgers.helpers.UserDataGenerator;
import ru.stellarburgers.models.User;

public class RegistrationTests extends BaseTest {
    private UserClient userClient;
    private User testUser;
    private String accessToken;

    @Before
    public void setUpTest() {
        userClient = new UserClient();
    }

    @After
    public void cleanUp() {
        if (accessToken != null) {
            Response deleteResponse = userClient.deleteUser(accessToken);
            System.out.println("Пользователь удален. Статус: " + deleteResponse.statusCode());
        }
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Проверяет, что после успешной регистрации происходит редирект на страницу входа")
    public void testSuccessfulRegistration() {
        // Шаг 1: Открыть страницу регистрации
        openRegistrationPage();

        // Шаг 2: Сгенерировать данные пользователя
        String name = UserDataGenerator.generateName();
        String email = UserDataGenerator.generateEmail();
        String password = UserDataGenerator.generateValidPassword();

        // Шаг 3: Выполнить регистрацию
        performRegistration(name, email, password);

        // Шаг 4: Сохранить данные пользователя для удаления
        saveTestUser(email, password, name);

        // Шаг 5: Ожидать редирект на страницу входа (через Page Object)
        waitForRedirectToLoginPage();

        // Шаг 6: Проверить URL после редиректа
        verifyRedirectUrl();

        // Шаг 7: Проверить отображение формы входа
        verifyLoginFormDisplayed();
    }

    @Step("Открыть страницу регистрации")
    private void openRegistrationPage() {
        driver.get(BASE_URL + "/register");
    }

    @Step("Выполнить регистрацию с именем {name}, email {email}")
    private void performRegistration(String name, String email, String password) {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register(name, email, password);
    }

    @Step("Сохранить данные тестового пользователя: {email}")
    private void saveTestUser(String email, String password, String name) {
        testUser = new User(email, password, name);
        accessToken = null; // При регистрации через UI токен не получаем
    }

    @Step("Ожидать редирект на страницу входа")
    private void waitForRedirectToLoginPage() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.waitForRedirectToLoginPage();  // ✅ Используем метод Page Object
    }

    @Step("Проверить URL после редиректа")
    private void verifyRedirectUrl() {
        Assert.assertEquals("Редирект выполнен на неверный URL",
                BASE_URL + "/login", driver.getCurrentUrl());
    }

    @Step("Проверить отображение формы входа")
    private void verifyLoginFormDisplayed() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue("Форма входа не отображается после регистрации",
                loginPage.isLoginFormDisplayed());
    }

    @Test
    @DisplayName("Ошибка для некорректного пароля")
    @Description("Проверяет, что при пароле меньше 6 символов появляется ошибка")
    public void testInvalidPasswordError() {
        // Шаг 1: Открыть страницу регистрации
        openRegistrationPage();

        // Шаг 2: Сгенерировать данные пользователя с невалидным паролем
        String name = UserDataGenerator.generateName();
        String email = UserDataGenerator.generateEmail();
        String password = UserDataGenerator.generateInvalidPassword();

        // Шаг 3: Выполнить регистрацию с невалидным паролем
        performRegistration(name, email, password);

        // Шаг 4: Проверить отображение ошибки пароля
        verifyPasswordErrorDisplayed();

        // Шаг 5: Проверить, что редирект не произошел
        verifyNoRedirectAfterInvalidPassword();
    }

    @Step("Проверить отображение ошибки пароля")
    private void verifyPasswordErrorDisplayed() {
        RegisterPage registerPage = new RegisterPage(driver);
        Assert.assertTrue("Сообщение об ошибке пароля не отображается",
                registerPage.isPasswordErrorDisplayed());
    }

    @Step("Проверить отсутствие редиректа при невалидном пароле")
    private void verifyNoRedirectAfterInvalidPassword() {
        RegisterPage registerPage = new RegisterPage(driver);
        Assert.assertTrue("Произошел редирект при невалидном пароле",
                registerPage.isRegisterButtonDisplayed());
        Assert.assertFalse("URL изменился при невалидном пароле",
                driver.getCurrentUrl().contains("/login"));
    }
}