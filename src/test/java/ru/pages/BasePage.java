package ru.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.concurrent.TimeUnit;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected JavascriptExecutor js;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        this.wait = new WebDriverWait(driver, 15);
        this.js = (JavascriptExecutor) driver;
    }

    protected WebDriverWait getWait() {
        return wait;
    }

    @Step("Ожидание загрузки страницы")
    public void waitForPageLoad() {
        js.executeScript("return document.readyState").equals("complete");
    }

    @Step("Ожидание URL содержит: {urlPart}")
    public void waitForUrlContains(String urlPart) {
        wait.until(ExpectedConditions.urlContains(urlPart));
    }

    @Step("Ожидание URL: {url}")
    public void waitForUrl(String url) {
        wait.until(ExpectedConditions.urlToBe(url));
    }
}