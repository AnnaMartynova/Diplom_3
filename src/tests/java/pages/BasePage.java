package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected JavascriptExecutor js;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 15); // Увеличил таймаут для надежности
        this.js = (JavascriptExecutor) driver;
    }

    // Метод для скролла к элементу
    protected void scrollToElement(org.openqa.selenium.WebElement element) {
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // Метод для паузы (только при необходимости)
    protected void waitForPageLoad() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}