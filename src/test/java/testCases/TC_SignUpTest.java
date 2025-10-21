package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import pageObjects.SignUpPage;
import pageObjects.LoginPage;
import utilities.BaseClass;
import java.time.Duration;

public class TC_SignUpTest extends BaseClass {

    @Test
    public void verifyUserSignUp() throws InterruptedException {
        SignUpPage signUp = new SignUpPage(driver);

        // 1️⃣ Click Sign Up button in header
        signUp.clickHeaderSignUp();
        Thread.sleep(2000);

        // 2️⃣ Use static email for testing (already registered)
        String email = "amypruthi03@gmail.com";

        System.out.println("📝 Filling Sign-Up form...");
        signUp.enterFirstName("Amy");
        signUp.enterLastName("Pruthi");
        signUp.enterEmail(email);
        signUp.enterConfirmEmail(email);
        signUp.agreeToPrivacyPolicy();
        signUp.clickSignUp();

        Thread.sleep(3000);

        // 3️⃣ Handle already registered email
        if (signUp.isEmailAlreadyRegistered()) {
            System.out.println("⚠️ Email already registered — navigating to login page...");
            signUp.clickHeaderLogin();

            // ✅ Wait for login page and email field
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.urlContains("/login"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
            wait.until(ExpectedConditions.elementToBeClickable(By.id("email")));

            LoginPage login = new LoginPage(driver);

            if (login.isLoginPageDisplayed()) {
                System.out.println("✅ Navigated to Login Page successfully.");

                // ⏳ Wait before entering email
                System.out.println("⏳ Waiting for 15 seconds before filling email...");
                Thread.sleep(15000);

                // 4️⃣ Enter email and click Send OTP
                login.enterEmail(email);
                System.out.println("📧 Entered email: " + email);
                login.clickSendOtp();
                System.out.println("📨 Clicked 'Send OTP' button.");

                // 5️⃣ Wait for manual OTP entry
                System.out.println("⏳ Please manually enter OTP on screen...");
                Thread.sleep(20000);

                // 6️⃣ Click Verify OTP
                WebElement verifyBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Verify OTP']"))
                );
                verifyBtn.click();
                System.out.println("✅ Clicked 'Verify OTP' button.");

                // 7️⃣ Check login success
                try {
                    wait.until(ExpectedConditions.urlContains("/dashboard"));
                    System.out.println("🎉 Login successful — redirected to dashboard!");
                } catch (Exception e) {
                    System.out.println("❌ Login failed or dashboard not loaded.");
                }

            } else {
                System.out.println("❌ Failed to navigate to Login Page.");
            }

        } else {
            System.out.println("✅ Sign-Up completed! Proceed to verification.");
        }
    }
}
