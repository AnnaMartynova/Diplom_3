package tests;

import base.BaseTest;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.Assert;
import pages.MainPage;


public class ConstructorTests extends BaseTest {

    @Test
    @DisplayName("Конструктор: раздел 'Булки' отображается по умолчанию")
    public void testBunsSectionDisplayedByDefault() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);

        Assert.assertTrue("Раздел 'Булки' не активен по умолчанию",
                mainPage.isBunsSectionSelected());
    }

    @Test
    @DisplayName("Конструктор: заголовок 'Булки' отображается по умолчанию")
    public void testBunsHeaderDisplayedByDefault() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);

        Assert.assertTrue("Заголовок 'Булки' не отображается по умолчанию",
                mainPage.isBunsHeaderDisplayed());
    }

    @Test
    @DisplayName("Конструктор: клик на 'Соусы' активирует раздел соусов")
    public void testClickOnSaucesActivatesSaucesSection() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesSection();

        Assert.assertTrue("Раздел 'Соусы' не активировался после клика",
                mainPage.isSaucesSectionSelected());
    }

    @Test
    @DisplayName("Конструктор: клик на 'Соусы' показывает заголовок соусов")
    public void testClickOnSaucesShowsSaucesHeader() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesSection();

        Assert.assertTrue("Заголовок 'Соусы' не отображается после клика",
                mainPage.isSaucesHeaderDisplayed());
    }

    @Test
    @DisplayName("Конструктор: клик на 'Соусы' деактивирует раздел булок")
    public void testClickOnSaucesDeactivatesBunsSection() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesSection();

        Assert.assertFalse("Раздел 'Булки' остался активным после клика на Соусы",
                mainPage.isBunsSectionSelected());
    }

    @Test
    @DisplayName("Конструктор: клик на 'Начинки' активирует раздел начинок")
    public void testClickOnFillingsActivatesFillingsSection() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsSection();

        Assert.assertTrue("Раздел 'Начинки' не активировался после клика",
                mainPage.isFillingsSectionSelected());
    }

    @Test
    @DisplayName("Конструктор: клик на 'Начинки' показывает заголовок начинок")
    public void testClickOnFillingsShowsFillingsHeader() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingsSection();

        Assert.assertTrue("Заголовок 'Начинки' не отображается после клика",
                mainPage.isFillingsHeaderDisplayed());
    }

    @Test
    @DisplayName("Конструктор: клик на 'Начинки' деактивирует раздел соусов")
    public void testClickOnFillingsDeactivatesSaucesSection() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesSection();
        mainPage.clickFillingsSection();

        Assert.assertFalse("Раздел 'Соусы' остался активным после клика на Начинки",
                mainPage.isSaucesSectionSelected());
    }

    @Test
    @DisplayName("Конструктор: клик на 'Булки' после другого раздела активирует булки")
    public void testClickOnBunsAfterOtherSection() {
        driver.get(BASE_URL);

        MainPage mainPage = new MainPage(driver);
        mainPage.clickSaucesSection();
        mainPage.clickBunsSection();

        Assert.assertTrue("Раздел 'Булки' не активировался после клика",
                mainPage.isBunsSectionSelected());
    }
}
