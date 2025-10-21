package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {
    WebDriver driver;
    WebDriverWait wait;

    // ✅ Locators
    private By dashboardHeader = By.xpath("//h3[contains(text(),'Welcome back')]");
    private By courseGrid = By.id("custom-grid-wrapper");
    private By aiFoundationCourseTitle = By.xpath("//div[contains(@class,'font-montserrat') and normalize-space(text())='AI+ Foundation™']");
    private By aiFoundationViewButton = By.xpath("//div[contains(@class,'font-montserrat') and normalize-space(text())='AI+ Foundation™']/ancestor::div[contains(@class,'flex flex-col')]/following-sibling::button[contains(.,'View Course')]");

    // ✅ Constructor
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ✅ Wait until dashboard page is visible
    public boolean isDashboardLoaded() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader));
            wait.until(ExpectedConditions.visibilityOfElementLocated(courseGrid));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // ✅ Verify AI+ Foundation course is visible
    public boolean isAIFoundationCourseVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(aiFoundationCourseTitle));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // ✅ Click the “View Course” button
    public void clickAIFoundationViewCourse() {
        WebElement viewButton = wait.until(ExpectedConditions.elementToBeClickable(aiFoundationViewButton));

        // Scroll into view for safety
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", viewButton);

        viewButton.click();
    }
}
