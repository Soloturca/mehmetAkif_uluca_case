package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LeverApplicationPage extends BasePage {

    public LeverApplicationPage(WebDriver driver) {
        super(driver);
        System.out.println("LeverApplicationPage initialized");
    }

    public boolean isLeverPage() {
        System.out.println("Checking if current page is Lever page");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.urlContains("lever.co"));
            System.out.println("Lever page detected");
            return true;
        } catch (Exception e) {
            System.out.println("Lever page NOT detected");
            return false;
        }
    }
}
