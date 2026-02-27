package ru.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.base.BaseTest;
import ru.pages.MainPage;


public class ConstructorTests extends BaseTest {

    @Test
    @DisplayName("Раздел 'Булки' активен по умолчанию")
    @Description("Проверяет, что при загрузке страницы активен раздел булок")
    public void testBunsSectionActiveByDefault() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);

        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(".//h2[text()='Булки']")));

        Assert.assertTrue("Раздел 'Булки' не активен по умолчанию",
                mainPage.isBunsSectionSelected());
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Description("Проверяет, что клик на вкладку 'Соусы' активирует раздел соусов")
    public void testSaucesSectionClick() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesSection();

        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.attributeContains(
                By.xpath(".//span[text()='Соусы']/parent::div"),
                "class", "current"));

        Assert.assertTrue("Раздел 'Соусы' не активировался",
                mainPage.isSaucesSectionSelected());
        Assert.assertFalse("Раздел 'Булки' остался активным",
                mainPage.isBunsSectionSelected());
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    @Description("Проверяет, что клик на вкладку 'Начинки' активирует раздел начинок")
    public void testFillingsSectionClick() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsSection();

        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.attributeContains(
                By.xpath(".//span[text()='Начинки']/parent::div"),
                "class", "current"));

        Assert.assertTrue("Раздел 'Начинки' не активировался",
                mainPage.isFillingsSectionSelected());
        Assert.assertFalse("Раздел 'Соусы' остался активным",
                mainPage.isSaucesSectionSelected());
    }
}