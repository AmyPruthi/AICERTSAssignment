package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators
    By emailField = By.id("email");
    By sendOtpBtn = By.xpath("//button[normalize-space()='Send OTP']");
    By verifyOtpBtn = By.xpath("//button[normalize-space()='Verify OTP']");

    // Check if login page is visible
    public boolean isLoginPageDisplayed() {
        try {
            WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
            return emailInput.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    // Enter email using JS (for React input fields)
    public void enterEmail(String email) {
        WebElement emailInput = wait.until(ExpectedConditions.elementToBeClickable(emailField));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", emailInput);
        emailInput.click();
        emailInput.clear();

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                emailInput, email);

        System.out.println("📧 Entered email: " + email);
    }

    // Click Send OTP
    public void clickSendOtp() {
        WebElement sendButton = wait.until(ExpectedConditions.elementToBeClickable(sendOtpBtn));
        sendButton.click();
        System.out.println("📨 Clicked 'Send OTP' button.");
    }

    // Wait for Verify OTP button (after manual OTP entry)
    public void waitForVerifyOtpAndClick() {
        WebElement verifyBtn = wait.until(ExpectedConditions.elementToBeClickable(verifyOtpBtn));
        verifyBtn.click();
        System.out.println("✅ Clicked 'Verify OTP' button.");
    }

    // Wait for dashboard redirect
    public boolean waitForDashboard() {
        try {
            wait.until(ExpectedConditions.urlContains("/dashboard"));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
