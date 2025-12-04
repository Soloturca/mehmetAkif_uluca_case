package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class BasePage {
    protected static WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        BasePage.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(15));
        System.out.println("BasePage initialized");
    }

    public void open(String url) {
        System.out.println("Opening URL: " + url);
        driver.get(url);
    }

    protected WebElement waitForVisible(By locator) {
        System.out.println("Waiting for element visible: " + locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        System.out.println("Clicking element: " + locator);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected WebElement find(By locator) {
        System.out.println("Finding element: " + locator);
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected java.util.List<WebElement> findAll(By locator) {
        System.out.println("Finding all elements: " + locator);
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    protected boolean isVisible(By locator) {
        try {
            System.out.println("Checking visibility of: " + locator);
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            System.out.println("Element not visible: " + locator);
            return false;
        }
    }

    public void switchToLastWindow() {
        System.out.println("Switching to last window");
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }
    }
}
