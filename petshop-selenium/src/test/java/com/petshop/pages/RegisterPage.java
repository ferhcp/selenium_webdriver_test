package com.petshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(id = "pet-name")
    private WebElement petNameInput;

    @FindBy(id = "pet-owner")
    private WebElement petOwnerInput;

    @FindBy(id = "pet-species")
    private WebElement petSpeciesSelect;

    @FindBy(id = "pet-age")
    private WebElement petAgeInput;

    @FindBy(id = "pet-notes")
    private WebElement petNotesTextarea;

    @FindBy(id = "pet-vaccinated")
    private WebElement petVaccinatedCheckbox;

    @FindBy(id = "save-pet-button")
    private WebElement savePetButton;

    @FindBy(id = "clear-form-button")
    private WebElement clearFormButton;

    @FindBy(id = "pet-success")
    private WebElement petSuccessMessage;

    @FindBy(id = "pets-table-body")
    private WebElement petsTableBody;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }


    public void fillPetName(String name) {
        petNameInput.clear();
        petNameInput.sendKeys(name);
    }

    public void fillOwnerName(String owner) {
        petOwnerInput.clear();
        petOwnerInput.sendKeys(owner);
    }

    public void selectSpecies(String visibleText) {
        new Select(petSpeciesSelect).selectByVisibleText(visibleText);
    }

    public void fillAge(String age) {
        petAgeInput.clear();
        petAgeInput.sendKeys(age);
    }

    public void fillNotes(String notes) {
        petNotesTextarea.clear();
        petNotesTextarea.sendKeys(notes);
    }

    public void checkVaccinated() {
        if (!petVaccinatedCheckbox.isSelected()) {
            petVaccinatedCheckbox.click();
        }
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(savePetButton)).click();
    }

    public void clickClearForm() {
        wait.until(ExpectedConditions.elementToBeClickable(clearFormButton)).click();
    }

 
    public void registerPet(String name, String owner, String species,
                            String age, boolean vaccinated) {
        fillPetName(name);
        fillOwnerName(owner);
        selectSpecies(species);
        fillAge(age);
        if (vaccinated) checkVaccinated();
        clickSave();
    }


    public boolean isRegisterPageActive() {
        return driver.findElement(By.id("register-page"))
                     .getAttribute("class").contains("active");
    }

    public boolean isSuccessMessageVisible() {
        return wait.until(ExpectedConditions.visibilityOf(petSuccessMessage))
                   .isDisplayed();
    }

    public int getPetsTableRowCount() {
        List<WebElement> rows = petsTableBody.findElements(By.tagName("tr"));
        return rows.size();
    }

    public boolean lastRowContainsPetName(String petName) {
        List<WebElement> rows = petsTableBody.findElements(By.tagName("tr"));
        if (rows.isEmpty()) return false;
        return rows.get(rows.size() - 1).getText().contains(petName);
    }

    public String getPetNameValue() {
        return petNameInput.getAttribute("value");
    }

    public boolean isVaccinatedChecked() {
        return petVaccinatedCheckbox.isSelected();
    }
}
