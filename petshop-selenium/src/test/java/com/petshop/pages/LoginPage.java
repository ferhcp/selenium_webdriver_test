package com.petshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    
    @FindBy(id = "login-username")
    private WebElement usernameInput;

    @FindBy(id = "login-password")
    private WebElement passwordInput;

    @FindBy(id = "login-submit")
    private WebElement loginButton;

    @FindBy(id = "login-success")
    private WebElement successMessage;

    @FindBy(id = "login-error")
    private WebElement errorMessage;

    @FindBy(id = "login-global-error")
    private WebElement globalErrorMessage;

    @FindBy(id = "user-status")
    private WebElement userStatusSpan;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }


    public void login(String username, String password) {
        usernameInput.clear();
        usernameInput.sendKeys(username);
        passwordInput.clear();
        passwordInput.sendKeys(password);
        loginButton.click();
    }

    public void loginWithValidCredentials() {
        login("admin", "123456");
    }


    public boolean isSuccessMessageVisible() {
        return wait.until(ExpectedConditions.visibilityOf(successMessage))
                   .isDisplayed();
    }

    public boolean isErrorMessageVisible() {
        return wait.until(ExpectedConditions.visibilityOf(errorMessage))
                   .isDisplayed();
    }

    public String getErrorMessageText() {
        wait.until(ExpectedConditions.visibilityOf(errorMessage));
        return errorMessage.getText();
    }

    public boolean isGlobalErrorVisible() {
        return wait.until(ExpectedConditions.visibilityOf(globalErrorMessage))
                   .isDisplayed();
    }

    public String getGlobalErrorText() {
        wait.until(ExpectedConditions.visibilityOf(globalErrorMessage));
        return globalErrorMessage.getText();
    }

    public String getUserStatusText() {
        return userStatusSpan.getText();
    }

    public boolean isLoginPageActive() {
        return driver.findElement(By.id("login-page"))
                     .getAttribute("class").contains("active");
    }
}
