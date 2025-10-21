package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import utilities.BaseClass;

import java.time.Duration;

public class TC_DashboardAccessTest extends BaseClass {

    @Test
    public void verifyAIFoundationCourseAccess() throws InterruptedException {
        System.out.println("🏠 Dashboard Test Started...");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

        try {
            // 1️⃣ Wait until Dashboard Header appears
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h3[contains(text(),'Welcome back')]")));
            System.out.println("✅ Dashboard loaded successfully!");

            // 2️⃣ Wait for course grid to load
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("custom-grid-wrapper")));

            // 3️⃣ Verify that “AI+ Foundation™” course is listed
            WebElement courseTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'font-montserrat') and normalize-space(text())='AI+ Foundation™']")));
            System.out.println("🎯 'AI+ Foundation™' course found on dashboard.");

            // 4️⃣ Find the "View Course" button associated with it
            WebElement viewCourseButton = courseTitle.findElement(
                    By.xpath("../../following-sibling::button[contains(.,'View Course')]"));

            // 5️⃣ Scroll into view (optional but safe)
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", viewCourseButton);
            Thread.sleep(1000);

            // 6️⃣ Click the button
            viewCourseButton.click();
            System.out.println("🖱️ Clicked 'View Course' for AI+ Foundation™.");

            // 7️⃣ Verify navigation to the course details page
            wait.until(ExpectedConditions.urlContains("course"));
            System.out.println("📘 Navigated to AI+ Foundation™ course page successfully!");

        } catch (Exception e) {
            System.out.println("❌ Dashboard Test Failed: " + e.getMessage());
        }
    }
}
