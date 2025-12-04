package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CareersPage extends BasePage {

    private final By LOCATIONS = By.xpath("//*[@id=\"career-our-location\"]");
    private final By TEAMS = By.xpath("//*[@id=\"career-find-our-calling\"]");
    private final By LIFEATINSIDER = By.xpath("/html/body/div[1]/section[4]/div/div");

    public CareersPage(WebDriver driver) {
        super(driver);
        System.out.println("CareersPage initialized");
    }

    public boolean hasLocations() {
        System.out.println("Checking Locations block visibility");
        return isVisible(LOCATIONS);
    }

    public boolean hasTeams() {
        System.out.println("Checking Teams block visibility");
        return isVisible(TEAMS);
    }

    public boolean hasLife() {
        System.out.println("Checking Life at Insider block visibility");
        return isVisible(LIFEATINSIDER);
    }
}
