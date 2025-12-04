package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class QAPage extends BasePage {

    private final WebDriverWait wait;

    private final By SEE_ALL_QA_JOBS = By.xpath("//*[@id='page-head']//*[contains(text(),'See all QA jobs')]");
    private final By LOCATION_SELECT = By.id("select2-filter-by-location-container");
    private final By DEPARTMENT_SELECT = By.id("select2-filter-by-department-container");
    private final By SELECT2_OPTIONS = By.cssSelector("ul.select2-results__options");
    private final By JOB_LIST = By.cssSelector("#jobs-list > div");
    private final By VIEW_ROLE = By.xpath("//*[@id='jobs-list']//*[contains(text(),'View Role')]");

    public QAPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        System.out.println("QAPage initialized");
    }

    public void openQA() {
        System.out.println("Opening QA page");
        open("https://useinsider.com/careers/quality-assurance/");
    }

    public void clickSeeAll() {
        System.out.println("Clicking 'See All QA Jobs'");
        try {
            WebElement seeAllQaJobs = wait.until(ExpectedConditions.elementToBeClickable(SEE_ALL_QA_JOBS));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", seeAllQaJobs);
            seeAllQaJobs.click();
        } catch (Exception e) {
            throw new AssertionError("FAILED: 'See all QA jobs' button not clickable or not found.", e);
        }
    }

    public void filterLocation(String text) {
        System.out.println("Filtering Location: " + text);
        try {
            WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(LOCATION_SELECT));
            dropdown.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(SELECT2_OPTIONS));
            By option = By.xpath("//li[contains(text(),'" + text + "')]");
            WebElement opt = wait.until(ExpectedConditions.elementToBeClickable(option));
            opt.click();
        } catch (Exception e) {
            throw new AssertionError("FAILED: Cannot select Location: " + text, e);
        }
    }

    public void filterDepartment(String text) {
        System.out.println("Filtering Department: " + text);
        try {
            WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(DEPARTMENT_SELECT));
            dropdown.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(SELECT2_OPTIONS));
            By option = By.xpath("//li[contains(text(),'" + text + "')]");
            WebElement opt = wait.until(ExpectedConditions.elementToBeClickable(option));
            opt.click();
        } catch (Exception e) {
            throw new AssertionError("FAILED: Cannot select Department: " + text, e);
        }
    }

    public List<WebElement> getJobs() {
        System.out.println("Getting list of jobs");
        return findAll(JOB_LIST);
    }

    public boolean validateJobs(String expectedPosition, String expectedDepartment, String expectedLocation) {
        System.out.println("Validating jobs");
        List<WebElement> jobs = getJobs();
        for (int i = 0; i < jobs.size(); i++) {
            WebElement job = jobs.get(i);
            WebElement positionEl = job.findElement(By.cssSelector(".position-title.font-weight-bold"));
            WebElement departmentEl = job.findElement(By.cssSelector(".position-department.text-large.font-weight-600.text-primary"));
            WebElement locationEl = job.findElement(By.cssSelector(".position-location.text-large"));

            String positionTxt = positionEl.getText().toLowerCase().trim();
            String departmentTxt = departmentEl.getText().toLowerCase().trim();
            String locationTxt = locationEl.getText().toLowerCase().trim();

            boolean position = positionTxt.contains(expectedPosition.toLowerCase());
            boolean department = departmentTxt.contains(expectedDepartment.toLowerCase());
            boolean location = locationTxt.contains(expectedLocation.toLowerCase());

            if (!position || !department || !location) {
                System.out.println("Job validation failed for job index " + i + ":");
                if (!position) System.out.println(" - Position mismatch: " + positionTxt);
                if (!department) System.out.println(" - Department mismatch: " + departmentTxt);
                if (!location) System.out.println(" - Location mismatch: " + locationTxt);
                return false;
            }
        }
        System.out.println("All jobs validated successfully");
        return true;
    }

    public void clickViewRole() {
        System.out.println("Clicking 'View Role' button");
        try {
            WebElement jobContainer = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='jobs-list']/div/div"))
            );
            WebElement viewRole = jobContainer.findElement(VIEW_ROLE);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", jobContainer);

            Actions actions = new Actions(driver);
            actions.moveToElement(jobContainer)
                    .pause(Duration.ofMillis(500))
                    .moveToElement(viewRole)
                    .click()
                    .build()
                    .perform();
        } catch (Exception e) {
            throw new AssertionError("FAILED: 'View Role' button could not be hovered or clicked.", e);
        }
    }
}
