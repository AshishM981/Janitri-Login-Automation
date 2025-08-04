package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By userIdInput = By.xpath("//input[@placeholder='Enter your User ID']");
    By passwordInput = By.xpath("//input[@placeholder='Enter your Password']");
    By loginButton = By.xpath("//button[@class = 'login-button']");
    By eyeIcon = By.xpath("//img[@alt='Password Not Visible']");

    public boolean testLoginButtonDisabledWhenFieldAreEmpty() {
        driver.findElement(loginButton).click();
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[@class='normal-text']")));
            return error.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean testPasswordMaskedbutton() {
        driver.findElement(passwordInput).sendKeys("sample123");
        String typeBefore = driver.findElement(passwordInput).getAttribute("type");
        driver.findElement(eyeIcon).click();
        String typeAfter = driver.findElement(passwordInput).getAttribute("type");
        return !typeBefore.equals(typeAfter); // true if toggle works
    }

    public String testInvalidLoginShowErrorMsg() {
        driver.findElement(userIdInput).sendKeys("wrong@email.com");
        driver.findElement(passwordInput).sendKeys("wrongpass");
        driver.findElement(loginButton).click();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[text() = 'Invalid Credentials']"))); // or use className
            return error.getText();
        } catch (TimeoutException e) {
            System.out.println("DEBUG: No error message found after invalid login.");
            System.out.println("DEBUG: PAGE SOURCE:\n" + driver.getPageSource());
            return "";  // empty means fail
        }
    }


    public boolean areElementsPresent() {
        return driver.findElement(userIdInput).isDisplayed()
                && driver.findElement(passwordInput).isDisplayed()
                && driver.findElement(loginButton).isDisplayed()
                && driver.findElement(eyeIcon).isDisplayed();
    }
}
