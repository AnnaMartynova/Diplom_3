package tests;


import base.BaseTest;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Test;
import org.junit.Assert;
import pages.ForgotPasswordPage;
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;

import static ru.stellarburgers.helpers.UserDataGenerator.*;

public class LoginTests extends BaseTest {
    private String testEmail;
    private String testPassword;
    private String testName;

    @Before
    public void createTestUser() {
        testName = generateName();
        testEmail = generateEmail();
        testPassword = generateValidPassword();

        driver.get(BASE_URL + "/register");
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.register(testName, testEmail, testPassword);
    }

    @Test
    @DisplayName("Вход: кнопка 'Войти в аккаунт' на главной открывает форму входа")
    public void testLoginButtonOnMainPageOpensLoginForm() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);

        Assert.assertTrue("Форма входа не открылась", loginPage.isLoginFormDisplayed());
    }

    @Test
    @DisplayName("Вход: через кнопку 'Войти в аккаунт' на главной")
    public void testLoginViaMainPageButton() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(testEmail, testPassword);

        Assert.assertTrue("Вход не выполнен через кнопку на главной",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход: кнопка 'Личный кабинет' на главной открывает форму входа")
    public void testPersonalAccountButtonOpensLoginForm() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccount();

        LoginPage loginPage = new LoginPage(driver);

        Assert.assertTrue("Форма входа не открылась по кнопке Личный кабинет",
                loginPage.isLoginFormDisplayed());
    }

    @Test
    @DisplayName("Вход: через кнопку 'Личный кабинет' на главной")
    public void testLoginViaPersonalAccount() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalAccount();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(testEmail, testPassword);

        Assert.assertTrue("Вход не выполнен через Личный кабинет",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход: ссылка 'Войти' в форме регистрации открывает форму входа")
    public void testLoginLinkInRegisterFormOpensLoginForm() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);

        Assert.assertTrue("Форма входа не открылась по ссылке из регистрации",
                loginPage.isLoginFormDisplayed());
    }

    @Test
    @DisplayName("Вход: через ссылку в форме регистрации")
    public void testLoginViaRegisterForm() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(testEmail, testPassword);

        MainPage mainPage = new MainPage(driver);

        Assert.assertTrue("Вход не выполнен через форму регистрации",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход: ссылка 'Войти' в форме восстановления пароля открывает форму входа")
    public void testLoginLinkInForgotPasswordFormOpensLoginForm() {
        driver.get(BASE_URL + "/forgot-password");

        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);

        Assert.assertTrue("Форма входа не открылась по ссылке из восстановления пароля",
                loginPage.isLoginFormDisplayed());
    }

    @Test
    @DisplayName("Вход: через ссылку в форме восстановления пароля")
    public void testLoginViaForgotPasswordForm() {
        driver.get(BASE_URL + "/forgot-password");

        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(testEmail, testPassword);

        MainPage mainPage = new MainPage(driver);

        Assert.assertTrue("Вход не выполнен через форму восстановления пароля",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход: неверный пароль не выполняет вход")
    public void testInvalidPasswordDoesNotLogin() {
        driver.get(BASE_URL + "/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(testEmail, "wrongpassword");

        Assert.assertTrue("Форма входа не доступна после неверного пароля",
                loginPage.isLoginFormDisplayed());
    }
}
