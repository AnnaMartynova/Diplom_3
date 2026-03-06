package ru.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {
    protected WebDriver driver;
    protected static final String BASE_URL = "https://stellarburgers.education-services.ru";
    protected static final String BROWSER = System.getProperty("browser", "chrome").toLowerCase();

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--remote-allow-origins=*");

        if (BROWSER.equals("yandex")) {
            String yandexPath = "/Applications/Yandex.app/Contents/MacOS/Yandex";
            options.setBinary(yandexPath);
            System.out.println("Запуск тестов в Яндекс Браузере");
        } else {
            System.out.println("Запуск тестов в Google Chrome");
        }

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public String getBrowserName() {
        return BROWSER.equals("yandex") ? "Яндекс.Браузер" : "Google Chrome";
    }
}