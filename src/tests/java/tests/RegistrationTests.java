package tests;

import base.BaseTest;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.Assert;
import org.junit.Before;

import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;
import ru.stellarburgers.helpers.UserDataGenerator;

public class RegistrationTests extends BaseTest {

    @Before
    public void setUpTest() {
        System.out.println("Запуск тестов регистрации в " + getBrowserName());
    }

    @Test
    @DisplayName("Регистрация: форма регистрации открывается")
    public void testRegistrationPageOpens() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);

        Assert.assertTrue("Поле имени не доступно", registerPage.isNameFieldDisplayed());
        Assert.assertTrue("Поле email не доступно", registerPage.isEmailFieldDisplayed());
        Assert.assertTrue("Поле пароля не доступно", registerPage.isPasswordFieldDisplayed());
        Assert.assertTrue("Кнопка регистрации не доступна", registerPage.isRegisterButtonDisplayed());
    }

    @Test
    @DisplayName("Регистрация: успешная регистрация")
    public void testSuccessfulRegistration() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        String name = UserDataGenerator.generateName();
        String email = UserDataGenerator.generateEmail();
        String password = UserDataGenerator.generateValidPassword();

        registerPage.register(name, email, password);

        // После успешной регистрации должен быть редирект на страницу входа
        LoginPage loginPage = new LoginPage(driver);

        // Ждем появления формы входа
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue("После регистрации не открылась страница входа",
                loginPage.isLoginFormDisplayed());
    }

    @Test
    @DisplayName("Регистрация: созданный пользователь может войти в систему")
    public void testCreatedUserCanLogin() {
        // Регистрация
        driver.get(BASE_URL + "/register");
        RegisterPage registerPage = new RegisterPage(driver);
        String name = UserDataGenerator.generateName();
        String email = UserDataGenerator.generateEmail();
        String password = UserDataGenerator.generateValidPassword();
        registerPage.register(name, email, password);

        // Ждем редиректа на страницу входа
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Вход
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        // Ждем загрузки главной страницы
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        MainPage mainPage = new MainPage(driver);

        Assert.assertTrue("Пользователь не вошел в систему после регистрации",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Регистрация: пароль менее 6 символов показывает ошибку")
    public void testPasswordLessThan6CharsShowsError() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        String name = UserDataGenerator.generateName();
        String email = UserDataGenerator.generateEmail();
        String password = UserDataGenerator.generateInvalidPassword(); // 1-5 символов

        registerPage.register(name, email, password);

        // Ждем появления сообщения об ошибке
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue("Сообщение об ошибке пароля не отображается",
                registerPage.isPasswordErrorDisplayed());

        // Проверяем, что остались на странице регистрации
        Assert.assertTrue("После ошибки произошел редирект",
                registerPage.isRegisterButtonDisplayed());
    }

    @Test
    @DisplayName("Регистрация: пароль 6 символов успешно регистрирует")
    public void testPasswordExactly6CharsSuccess() {
        driver.get(BASE_URL + "/register");

        RegisterPage registerPage = new RegisterPage(driver);
        String name = UserDataGenerator.generateName();
        String email = UserDataGenerator.generateEmail();
        String password = UserDataGenerator.generateMinValidPassword(); // ровно 6 символов

        registerPage.register(name, email, password);

        // Ждем редиректа на страницу входа
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        LoginPage loginPage = new LoginPage(driver);

        // Проверяем, что открылась страница входа
        Assert.assertTrue("Для пароля из 6 символов не открылась страница входа",
                loginPage.isLoginFormDisplayed());

        // Проверяем, что нет сообщения об ошибке
        Assert.assertFalse("Сообщение об ошибке отображается для пароля из 6 символов",
                registerPage.isPasswordErrorDisplayed());
    }
}