package com.petshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

   
    @FindBy(id = "promotion-button")
    private WebElement promotionButton;

    @FindBy(id = "promotion-message")
    private WebElement promotionMessage;

    @FindBy(id = "logout-button")
    private WebElement logoutButton;

    @FindBy(id = "open-register-page")
    private WebElement goToRegisterButton;

    @FindBy(id = "services-table")
    private WebElement servicesTable;

    @FindBy(id = "user-status")
    private WebElement userStatusSpan;

    
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    

    public void clickPromotion() {
        wait.until(ExpectedConditions.elementToBeClickable(promotionButton)).click();
    }

    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

    public void clickGoToRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(goToRegisterButton)).click();
    }

    

    public boolean isHomePageActive() {
        return driver.findElement(By.id("home-page"))
                     .getAttribute("class").contains("active");
    }

    public boolean isPromotionMessageVisible() {
        return wait.until(ExpectedConditions.visibilityOf(promotionMessage))
                   .isDisplayed();
    }

    public String getPromotionMessageText() {
        wait.until(ExpectedConditions.visibilityOf(promotionMessage));
        return promotionMessage.getText();
    }

    public String getUserStatusText() {
        return userStatusSpan.getText();
    }

    public boolean isServicesTableVisible() {
        return servicesTable.isDisplayed();
    }

    
    public int getServicesTableRowCount() {
        List<WebElement> rows = servicesTable.findElements(By.cssSelector("tbody tr"));
        return rows.size();
    }
}
