package testCases;

import org.testng.annotations.Test;
import utilities.BaseClass;
import pageObjects.LoginPage;

public class TC_LoginTest extends BaseClass {

    @Test
    public void verifyUserCanLogin() throws InterruptedException {
        LoginPage login = new LoginPage(driver);

        // Step 1: Open login page
        driver.get("https://www.aicerts.ai/login");
        System.out.println("🌐 Navigated to Login Page.");

        // Step 2: Verify login page loaded
        if (!login.isLoginPageDisplayed()) {
            System.out.println("❌ Login page did not load properly.");
            return;
        }

        // Step 3: Enter email
        String email = "amypruthi03@gmail.com"; // Change if needed
        login.enterEmail(email);

        // Step 4: Click Send OTP
        login.clickSendOtp();

        // Step 5: Wait for manual OTP entry
        System.out.println("⏳ Waiting for you to enter OTP manually...");
        Thread.sleep(15000); // 15 seconds to manually enter OTP

        // Step 6: Click Verify OTP
        login.waitForVerifyOtpAndClick();

        // Step 7: Confirm dashboard
        if (login.waitForDashboard()) {
            System.out.println("✅ Login successful — Dashboard loaded!");
        } else {
            System.out.println("❌ Login failed — Dashboard not reached.");
        }
    }
}
