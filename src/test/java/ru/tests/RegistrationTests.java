package ru.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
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
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        String name = UserDataGenerator.generateName();
        String email = UserDataGenerator.generateEmail();
        String password = UserDataGenerator.generateValidPassword();

        registerPage.register(name, email, password);

        testUser = new User(email, password, name);

        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.urlContains("/login"));

        Assert.assertEquals("Редирект выполнен на неверный URL",
                BASE_URL + "/login", driver.getCurrentUrl());

        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue("Форма входа не отображается после регистрации",
                loginPage.isLoginFormDisplayed());
    }

    @Test
    @DisplayName("Ошибка для некорректного пароля")
    @Description("Проверяет, что при пароле меньше 6 символов появляется ошибка")
    public void testInvalidPasswordError() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        String name = UserDataGenerator.generateName();
        String email = UserDataGenerator.generateEmail();
        String password = UserDataGenerator.generateInvalidPassword();

        registerPage.register(name, email, password);

        Assert.assertTrue("Сообщение об ошибке пароля не отображается",
                registerPage.isPasswordErrorDisplayed());

        Assert.assertTrue("Произошел редирект при невалидном пароле",
                registerPage.isRegisterButtonDisplayed());
        Assert.assertFalse("URL изменился при невалидном пароле",
                driver.getCurrentUrl().contains("/login"));
    }
}