package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OTPVerificationPage {
    WebDriver driver;

    public OTPVerificationPage(WebDriver driver) {
        this.driver = driver;
    }

    By otpField = By.id("otpInput");
    By submitBtn = By.id("submitOtpButton");
    By resendBtn = By.id("resendOtpButton");

    public void enterOTP(String otp) {
        driver.findElement(otpField).sendKeys(otp);
    }

    public void submitOTP() {
        driver.findElement(submitBtn).click();
    }

    public void resendOTP() {
        driver.findElement(resendBtn).click();
    }
}
