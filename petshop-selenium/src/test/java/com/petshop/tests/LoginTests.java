package com.petshop.tests;

import com.petshop.base.BaseTest;
import com.petshop.pages.HomePage;
import com.petshop.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


@DisplayName("CT-LOGIN | Autenticación")
class LoginTests extends BaseTest {

    @Test
    @DisplayName("CT-LOGIN-01 | Debe realizar inicio de sesión con éxito usando credenciales válidas")
    void shouldLoginSuccessfully_whenValidCredentialsProvided() {
        LoginPage loginPage = new LoginPage(driver);
        HomePage  homePage  = new HomePage(driver);

        loginPage.loginWithValidCredentials();

        assertTrue(loginPage.isSuccessMessageVisible(),
                "El mensaje de éxito debe mostrarse después de un inicio de sesión válido.");

        wait.until(d -> homePage.isHomePageActive());
        assertTrue(homePage.isHomePageActive(),
                "El panel de control debe mostrarse después de un inicio de sesión exitoso.");

        assertTrue(homePage.getUserStatusText().contains("Admin logado"),
                "El estado del usuario debe indicar 'Admin logado'.");
    }

    @Test
    @DisplayName("CT-LOGIN-02 | Debe mostrar un mensaje de error con credenciales inválidas")
    void shouldShowErrorMessage_whenInvalidCredentialsProvided() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("usuario_errado", "senha_errada");

        assertTrue(loginPage.isErrorMessageVisible(),
                "El mensaje de error debe mostrarse para credenciales inválidas.");
        assertTrue(loginPage.getErrorMessageText().contains("Usuário ou senha inválidos"),
                "El texto del error debe orientar al usuario sobre las credenciales correctas.");

        assertTrue(loginPage.isLoginPageActive(),
                "El usuario no debe salir de la pantalla de inicio de sesión tras usar credenciales inválidas.");
    }

    @Test
    @DisplayName("CT-LOGIN-03 | Debe bloquear el acceso a páginas protegidas sin haber iniciado sesión")
    void shouldRedirectToLogin_whenAccessingProtectedPageWithoutAuthentication() {
        LoginPage loginPage = new LoginPage(driver);

        driver.findElement(org.openqa.selenium.By.id("nav-home")).click();

        assertTrue(loginPage.isLoginPageActive(),
                "El usuario no autenticado debe ser redirigido a la pantalla de inicio de sesión.");
        assertTrue(loginPage.isGlobalErrorVisible(),
                "Debe mostrarse el mensaje de advertencia de acceso restringido.");
        assertTrue(loginPage.getGlobalErrorText().contains("necessário estar logado"),
                "El texto debe indicar que el inicio de sesión es obligatorio.");
    }

    @Test
    @DisplayName("CT-LOGIN-04 | Debe impedir el acceso a la pantalla de inicio de sesión cuando el usuario ya está autenticado")
    void shouldBlockLoginPage_whenUserIsAlreadyAuthenticated() {
        LoginPage loginPage = new LoginPage(driver);
        HomePage  homePage  = new HomePage(driver);

        loginPage.loginWithValidCredentials();
        wait.until(d -> homePage.isHomePageActive());

        driver.findElement(org.openqa.selenium.By.id("nav-login")).click();

        assertTrue(homePage.isHomePageActive(),
                "El usuario autenticado no debe poder acceder a la pantalla de inicio de sesión.");
    }
}