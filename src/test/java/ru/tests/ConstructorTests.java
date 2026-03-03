package ru.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Test;
import ru.base.BaseTest;
import ru.pages.MainPage;

public class ConstructorTests extends BaseTest {

    @Test
    @DisplayName("Раздел 'Булки' активен по умолчанию")
    @Description("Проверяет, что при загрузке страницы активен раздел булок")
    public void testBunsSectionActiveByDefault() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForPageLoad();

        Assert.assertTrue("Раздел 'Булки' не активен по умолчанию",
                mainPage.isBunsSectionSelected());
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Description("Проверяет, что клик на вкладку 'Соусы' активирует раздел соусов")
    public void testSaucesSectionClick() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForPageLoad();
        mainPage.clickSaucesSection();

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
        mainPage.waitForPageLoad();
        mainPage.clickFillingsSection();

        Assert.assertTrue("Раздел 'Начинки' не активировался",
                mainPage.isFillingsSectionSelected());
        Assert.assertFalse("Раздел 'Булки' остался активным",
                mainPage.isBunsSectionSelected());
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы' и обратно к 'Булкам'")
    @Description("Проверяет возможность переключения между разделами")
    public void testSwitchBetweenSections() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.waitForPageLoad();

        // Переходим к соусам
        mainPage.clickSaucesSection();
        Assert.assertTrue("Раздел 'Соусы' не активировался",
                mainPage.isSaucesSectionSelected());

        // Возвращаемся к булкам
        mainPage.clickBunsSection();
        Assert.assertTrue("Раздел 'Булки' не активировался",
                mainPage.isBunsSectionSelected());
    }
}