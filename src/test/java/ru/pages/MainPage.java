package ru.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {
    private final By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    private final By placeOrderButton = By.xpath(".//button[text()='Оформить заказ']");
    private final By bunsHeader = By.xpath(".//h2[text()='Булки']");

    private final By bunsSection = By.xpath(".//span[text()='Булки']/parent::div");
    private final By saucesSection = By.xpath(".//span[text()='Соусы']/parent::div");
    private final By fillingsSection = By.xpath(".//span[text()='Начинки']/parent::div");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ожидание загрузки главной страницы")
    public void waitForPageLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(bunsHeader));
    }

    @Step("Клик по кнопке 'Войти в аккаунт'")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Клик по кнопке 'Личный кабинет'")
    public void clickPersonalAccount() {
        driver.findElement(personalAccountButton).click();
    }

    @Step("Клик по разделу 'Соусы'")
    public void clickSaucesSection() {
        driver.findElement(saucesSection).click();
        waitForSaucesSectionActive();
    }

    @Step("Клик по разделу 'Начинки'")
    public void clickFillingsSection() {
        driver.findElement(fillingsSection).click();
        waitForFillingsSectionActive();
    }

    @Step("Клик по разделу 'Булки'")
    public void clickBunsSection() {
        driver.findElement(bunsSection).click();
        waitForBunsSectionActive();
    }

    @Step("Ожидание активации раздела 'Соусы'")
    private void waitForSaucesSectionActive() {
        wait.until(ExpectedConditions.attributeContains(saucesSection, "class", "current"));
    }

    @Step("Ожидание активации раздела 'Начинки'")
    private void waitForFillingsSectionActive() {
        wait.until(ExpectedConditions.attributeContains(fillingsSection, "class", "current"));
    }

    @Step("Ожидание активации раздела 'Булки'")
    private void waitForBunsSectionActive() {
        wait.until(ExpectedConditions.attributeContains(bunsSection, "class", "current"));
    }

    @Step("Проверка, выбран ли раздел 'Булки'")
    public boolean isBunsSectionSelected() {
        try {
            String classAttribute = driver.findElement(bunsSection).getAttribute("class");
            return classAttribute != null && classAttribute.contains("current");
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверка, выбран ли раздел 'Соусы'")
    public boolean isSaucesSectionSelected() {
        try {
            String classAttribute = driver.findElement(saucesSection).getAttribute("class");
            return classAttribute != null && classAttribute.contains("current");
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверка, выбран ли раздел 'Начинки'")
    public boolean isFillingsSectionSelected() {
        try {
            String classAttribute = driver.findElement(fillingsSection).getAttribute("class");
            return classAttribute != null && classAttribute.contains("current");
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверка отображения кнопки 'Оформить заказ'")
    public boolean isPlaceOrderButtonDisplayed() {
        try {
            return driver.findElement(placeOrderButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверка отображения кнопки 'Войти в аккаунт'")
    public boolean isLoginButtonDisplayed() {
        try {
            return driver.findElement(loginButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    @Step("Ожидание отображения кнопки заказа")
    public void waitForOrderButtonVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(placeOrderButton));
    }
}