ackage com.petshop.tests;

import com.petshop.base.BaseTest;
import com.petshop.pages.HomePage;
import com.petshop.pages.LoginPage;
import com.petshop.pages.RegisterPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


@DisplayName("CT-HOME | Panel de Control")
class HomeTests extends BaseTest {

    private HomePage  homePage;
    private LoginPage loginPage;

    @BeforeEach
    void authenticate() {
        loginPage = new LoginPage(driver);
        homePage  = new HomePage(driver);

        loginPage.loginWithValidCredentials();
        wait.until(d -> homePage.isHomePageActive());
    }

    @Test
    @DisplayName("CT-HOME-01 | Debe mostrar la tabla de servicios con 4 elementos en el panel")
    void shouldDisplayServicesTable_withFourRows() {
        assertTrue(homePage.isServicesTableVisible(),
                "La tabla de servicios debe estar visible en el panel.");
        assertEquals(4, homePage.getServicesTableRowCount(),
                "La tabla debe contener exactamente 4 filas de servicios.");
    }

    @Test
    @DisplayName("CT-HOME-02 | Debe mostrar el mensaje de promoción al hacer clic en el botón Ver promoción")
    void shouldShowPromotionMessage_whenPromotionButtonClicked() {
        homePage.clickPromotion();
        driver.switchTo().alert().accept();

        assertTrue(homePage.isPromotionMessageVisible(),
                "El mensaje de promoción debe estar visible después de hacer clic.");
        assertTrue(homePage.getPromotionMessageText().contains("20% OFF"),
                "El mensaje debe mencionar el descuento de 20% OFF.");
    }

    @Test
    @DisplayName("CT-HOME-03 | Debe cerrar sesión y regresar a la pantalla de inicio de sesión")
    void shouldLogoutSuccessfully_andReturnToLoginPage() {
        homePage.clickLogout();

        assertTrue(loginPage.isLoginPageActive(),
                "Después de cerrar sesión, el usuario debe ser redirigido a la pantalla de inicio de sesión.");
        assertTrue(loginPage.getUserStatusText().contains("Deslogado"),
                "El estado del usuario debe indicar 'Deslogado' después de cerrar sesión.");
    }

    @Test
    @DisplayName("CT-HOME-04 | Debe navegar a la página de Registro al hacer clic en el botón correspondiente")
    void shouldNavigateToRegisterPage_whenCadastrarPetButtonClicked() {
        RegisterPage registerPage = new RegisterPage(driver);

        homePage.clickGoToRegister();

        assertTrue(registerPage.isRegisterPageActive(),
                "La página de Registro debe estar activa después de la navegación mediante el botón del panel.");
    }
}