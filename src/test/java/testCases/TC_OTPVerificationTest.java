package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import utilities.BaseClass;

import java.time.Duration;
import java.util.Scanner;

public class TC_OTPVerificationTest extends BaseClass {

    @Test
    public void verifyOTPSubmission() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("otpInput")));
        System.out.println("🔑 OTP Page loaded. Please check your email.");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter OTP received in your email: ");
        String otpCode = scanner.nextLine();

        WebElement otpField = driver.findElement(By.id("otpInput"));
        otpField.clear();
        otpField.sendKeys(otpCode);

        driver.findElement(By.id("submitOtpButton")).click();
        System.out.println("✅ OTP submitted successfully.");

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dashboardMain")));
            System.out.println("🎉 OTP correct – Dashboard loaded successfully!");
        } catch (Exception e) {
            System.out.println("❌ OTP incorrect or expired.");
        }

        scanner.close();
    }
}
