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
import ru.pages.ForgotPasswordPage;
import ru.pages.LoginPage;
import ru.pages.MainPage;
import ru.pages.RegisterPage;
import ru.stellarburgers.helpers.UserDataGenerator;
import ru.stellarburgers.models.User;

public class LoginTests extends BaseTest {
    private UserClient userClient;
    private User testUser;
    private String accessToken;

    @Before
    public void createTestUserViaApi() {
        userClient = new UserClient();

        testUser = new User(
                UserDataGenerator.generateEmail(),
                UserDataGenerator.generateValidPassword(),
                UserDataGenerator.generateName()
        );

        Response response = userClient.createUser(testUser);
        Assert.assertEquals("Не удалось создать тестового пользователя",
                200, response.statusCode());

        accessToken = userClient.getAccessToken();
        System.out.println("Создан тестовый пользователь: " + testUser.getEmail());
    }

    @After
    public void deleteTestUser() {
        if (accessToken != null) {
            Response deleteResponse = userClient.deleteUser(accessToken);
            System.out.println("Пользователь удален. Статус: " + deleteResponse.statusCode());
        }
    }

    private void performLoginAndVerify() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForOrderButtonVisible();

        Assert.assertTrue("Кнопка заказа не отображается после входа",
                mainPage.isPlaceOrderButtonDisplayed());

        Assert.assertFalse("Кнопка 'Войти в аккаунт' все еще отображается",
                mainPage.isLoginButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку 'Войти в аккаунт' на главной")
    @Description("Проверяет успешный вход через кнопку на главной странице")
    public void testLoginViaMainPageButton() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        performLoginAndVerify();
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    @Description("Проверяет успешный вход через кнопку Личного кабинета")
    public void testLoginViaPersonalAccount() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccount();

        performLoginAndVerify();
    }

    @Test
    @DisplayName("Вход через форму регистрации")
    @Description("Проверяет успешный вход через ссылку 'Войти' на странице регистрации")
    public void testLoginViaRegisterForm() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickLoginLink();

        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.urlContains("/login"));

        performLoginAndVerify();
    }

    @Test
    @DisplayName("Вход через форму восстановления пароля")
    @Description("Проверяет успешный вход через ссылку 'Войти' на странице восстановления пароля")
    public void testLoginViaForgotPasswordForm() {
        driver.get(BASE_URL + "/forgot-password");

        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.clickLoginLink();

        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.urlContains("/login"));

        performLoginAndVerify();
    }
}