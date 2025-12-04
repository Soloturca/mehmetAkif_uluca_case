package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.*;
import utils.DriverFactory;

import java.util.List;

public class InsiderTest {

    private WebDriver driver;


    private HomePage home;
    private CareersPage careers;
    private QAPage qa;
    private LeverApplicationPage lever;

    @BeforeClass
    public void setup() {
        driver = DriverFactory.createDriver();

        home = new HomePage(driver);
        careers = new CareersPage(driver);
        qa = new QAPage(driver);
        lever = new LeverApplicationPage(driver);
    }

    @Test
    public void testInsiderCareersFlow() throws InterruptedException {
        // 1. Visit useinsider and check home page opened
        home.openHome();
        Assert.assertTrue(home.isOpened(), "Home page should be opened and logo visible");

        // 2. Select the “Company” menu in the navigation bar, select “Careers” and check Career
        //page, its Locations, Teams, and Life at Insider blocks are open or not
        home.openCareers();
        Assert.assertTrue(careers.hasLocations(), "Locations block should be visible on Careers page");
        Assert.assertTrue(careers.hasTeams(), "Teams block should be visible on Careers page");
        Assert.assertTrue(careers.hasLife(), "Life at Insider block should be visible on Careers page");

        // 3. Go to QA page, click see all, filter by Istanbul, Turkey location and Quality Assurance Department
        qa.openQA();
        qa.clickSeeAll();
        Thread.sleep(10000);
        qa.filterLocation("Istanbul, Turkiye");
        qa.filterDepartment("Quality Assurance");
        Thread.sleep(10000);

        // 4. Check presence of jobs list
        List<WebElement> jobs = qa.getJobs();
        Assert.assertTrue(jobs.size() > 0, "Jobs list should not be empty after filtering");


        // 5. Validate job entries have expected texts
        Assert.assertTrue(qa.validateJobs("Quality Assurance", "Quality Assurance", "Istanbul, Turkiye"),
                "All job entries should have expected position, department, and location");






        // Click the view role button for first job and check Lever page
        qa.clickViewRole();
        Thread.sleep(3000);
        qa.switchToLastWindow();
        Assert.assertTrue(lever.isLeverPage(), "Clicking View Role should navigate to Lever application page");

    }

    @AfterClass
    public void teardown() {
        if (driver != null) driver.quit();
    }
}
