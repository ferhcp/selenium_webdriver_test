package com.petshop.tests;

import com.petshop.base.BaseTest;
import com.petshop.pages.HomePage;
import com.petshop.pages.LoginPage;
import com.petshop.pages.RegisterPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


@DisplayName("CT-REG | Registro de Mascotas")
class RegisterTests extends BaseTest {

    private RegisterPage registerPage;
    private int initialRowCount;

    @BeforeEach
    void authenticateAndNavigate() {
        LoginPage loginPage = new LoginPage(driver);
        HomePage  homePage  = new HomePage(driver);
        registerPage = new RegisterPage(driver);

        loginPage.loginWithValidCredentials();
        wait.until(d -> homePage.isHomePageActive());
        homePage.clickGoToRegister();
        wait.until(d -> registerPage.isRegisterPageActive());

        initialRowCount = registerPage.getPetsTableRowCount();
    }

    @Test
    @DisplayName("CT-REG-01 | Debe registrar una mascota con todos los campos completos y mostrar mensaje de éxito")
    void shouldRegisterPet_whenAllFieldsAreFilledCorrectly() {
        registerPage.registerPet("Bolt", "Fernando", "Cachorro 🐕", "3 anos", true);

        assertTrue(registerPage.isSuccessMessageVisible(),
                "El mensaje de éxito debe mostrarse después de un registro válido.");
        assertEquals(initialRowCount + 1, registerPage.getPetsTableRowCount(),
                "Se debe agregar una nueva fila a la tabla de mascotas.");
        assertTrue(registerPage.lastRowContainsPetName("Bolt"),
                "La última fila de la tabla debe contener el nombre de la mascota recién registrada.");
    }

    @Test
    @DisplayName("CT-REG-02 | Debe mostrar una alerta de validación al intentar guardar sin los campos obligatorios")
    void shouldShowAlert_whenMandatoryFieldsAreEmpty() {
        registerPage.clickSave();

        String alertText = driver.switchTo().alert().getText();
        assertTrue(alertText.contains("Nome do Pet") || alertText.contains("obrigatórios"),
                "La alerta debe indicar los campos obligatorios no completados.");
        driver.switchTo().alert().accept();

        assertEquals(initialRowCount, registerPage.getPetsTableRowCount(),
                "La tabla no debe modificarse cuando el formulario está incompleto.");
    }

    @Test
    @DisplayName("CT-REG-03 | Debe limpiar el formulario al hacer clic en el botón Limpiar campos")
    void shouldClearForm_whenClearButtonClicked() {
        registerPage.fillPetName("Luna");
        registerPage.fillOwnerName("Ana");
        registerPage.selectSpecies("Gato 🐈");
        registerPage.checkVaccinated();

        registerPage.clickClearForm();

        assertEquals("", registerPage.getPetNameValue(),
                "El campo Nombre de la Mascota debe estar vacío después de limpiar.");
        assertFalse(registerPage.isVaccinatedChecked(),
                "La casilla de verificación de vacunación debe desmarcarse después de limpiar.");
    }

    @Test
    @DisplayName("CT-REG-04 | Debe registrar múltiples mascotas y acumularlas en la tabla correctamente")
    void shouldAccumulatePets_whenMultiplePetsAreRegistered() {
        registerPage.registerPet("Thor",   "Carlos",   "Cachorro 🐕", "5 anos",  true);
        registerPage.registerPet("Mochi",  "Letícia",  "Gato 🐈",     "2 anos",  false);
        registerPage.registerPet("Tweety", "Roberto",  "Ave 🦜",      "1 ano",   true);

        assertEquals(initialRowCount + 3, registerPage.getPetsTableRowCount(),
                "La tabla debe acumular todas las mascotas registradas en la sesión.");
    }
}