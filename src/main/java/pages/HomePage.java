package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By COMPANY_MENU = By.xpath("//*[@id=\"navbarDropdownMenuLink\"][contains(normalize-space(),'Company')]");
    private final By CAREERS_MENU = By.xpath("//*[@id='navbarNavDropdown']//a[contains(text(),'Careers')]");
    private final By LOGO = By.xpath("//*[@id=\"navigation\"]/div[2]/a[1]/img");

    public HomePage(WebDriver driver) {
        super(driver);
        System.out.println("HomePage initialized");
    }

    public void openHome() {
        System.out.println("Opening Home page");
        open("https://useinsider.com/");
    }

    public boolean isOpened() {
        System.out.println("Checking if Home page is opened");
        return isVisible(LOGO);
    }

    public void openCareers() {
        System.out.println("Opening Careers page");
        try {
            click(COMPANY_MENU);
            Thread.sleep(3000);
            System.out.println("Clicked Company menu");
        } catch (Exception ignored) {}
        click(CAREERS_MENU);
        System.out.println("Clicked Careers menu");
    }
}
