package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SignUpPage {
    WebDriver driver;

    public SignUpPage(WebDriver driver) {
        this.driver = driver;
    }

    // ====== Header buttons ======
    By headerSignUpBtn = By.xpath("//header//button[text()='Sign Up']");  // Header Sign Up
    By headerLoginBtn = By.xpath("//header//button[text()='Login']");     // Header Login

    // ====== Form Locators ======
    By firstNameField = By.id("firstName");
    By lastNameField = By.id("lastName");
    By emailField = By.id("email");
    By confirmEmailField = By.id("confirmEmail");
    By agreeTermsBtn = By.id("agreeToTerms");  // <button role="checkbox">
    By signUpBtn = By.xpath("//button[text()='Sign up for Free Course']");
    By cancelBtn = By.xpath("//button[text()='Cancel']");
    By emailErrorMsg = By.xpath("//*[contains(text(),'already registered')]");

    // ====== Actions ======

    // Click "Sign Up" in header to open the signup form
    public void clickHeaderSignUp() {
        driver.findElement(headerSignUpBtn).click();
    }

    // Click "Login" in header
    public void clickHeaderLogin() {
        driver.findElement(headerLoginBtn).click();
    }

    public void enterFirstName(String firstName) {
        WebElement fn = driver.findElement(firstNameField);
        fn.clear();
        fn.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        WebElement ln = driver.findElement(lastNameField);
        ln.clear();
        ln.sendKeys(lastName);
    }

    public void enterEmail(String email) {
        WebElement em = driver.findElement(emailField);
        em.clear();
        em.sendKeys(email);
    }

    public void enterConfirmEmail(String email) {
        WebElement cem = driver.findElement(confirmEmailField);
        cem.clear();
        cem.sendKeys(email);
    }

    public void agreeToPrivacyPolicy() {
        WebElement btn = driver.findElement(agreeTermsBtn);
        String checked = btn.getAttribute("aria-checked");
        if (checked == null || checked.equals("false")) {
            btn.click();
        }
    }

    public void clickSignUp() {
        driver.findElement(signUpBtn).click();
    }

    public void clickCancel() {
        driver.findElement(cancelBtn).click();
    }

    public boolean isEmailAlreadyRegistered() {
        try {
            WebElement msg = driver.findElement(emailErrorMsg);
            return msg.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
