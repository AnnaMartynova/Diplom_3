package ru.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {
    private final By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    private final By placeOrderButton = By.xpath(".//button[text()='Оформить заказ']");

    private final By bunsSection = By.xpath(".//span[text()='Булки']/parent::div");
    private final By saucesSection = By.xpath(".//span[text()='Соусы']/parent::div");
    private final By fillingsSection = By.xpath(".//span[text()='Начинки']/parent::div");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public void clickPersonalAccount() {
        driver.findElement(personalAccountButton).click();
    }

    public void clickSaucesSection() {
        driver.findElement(saucesSection).click();
    }

    public void clickFillingsSection() {
        driver.findElement(fillingsSection).click();
    }

    public void waitForOrderButtonVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(placeOrderButton));
    }

    public boolean isBunsSectionSelected() {
        try {
            String classAttribute = driver.findElement(bunsSection).getAttribute("class");
            return classAttribute != null && classAttribute.contains("current");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSaucesSectionSelected() {
        try {
            String classAttribute = driver.findElement(saucesSection).getAttribute("class");
            return classAttribute != null && classAttribute.contains("current");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFillingsSectionSelected() {
        try {
            String classAttribute = driver.findElement(fillingsSection).getAttribute("class");
            return classAttribute != null && classAttribute.contains("current");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPlaceOrderButtonDisplayed() {
        try {
            return driver.findElement(placeOrderButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoginButtonDisplayed() {
        try {
            return driver.findElement(loginButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}