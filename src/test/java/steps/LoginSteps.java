package steps;

import hooks.navegador;
import pages.LoginPage;
import io.cucumber.java.en.*;
import static org.junit.Assert.*;
import java.nio.file.Paths;
import com.microsoft.playwright.Page;

public class LoginSteps {
   
    private LoginPage loginPage;

    // Constructor: inicializa LoginPage
    public LoginSteps() {
        loginPage = new LoginPage(navegador.getPage());
    }

    @Given("el usuario abre la página de login")
    public void abrirPaginaLogin() {
        loginPage.navigateToLogin();
    }

    @When("ingresa usuario {string} y contraseña {string}")
    public void ingresarCredenciales(String usuario, String clave) {
        loginPage.enterUsername(usuario);
        loginPage.enterPassword(clave);
        loginPage.clickLoginButton();
    }

    @Then("debería ver el inventario de productos")
    public void validarInventarioVisible() {
        assertTrue("El inventario no está visible", loginPage.isInventoryVisible());
        // Captura de pantalla del inventario
        navegador.getPage().screenshot(
        new Page.ScreenshotOptions().setPath(Paths.get("target/screenshots/inventario.png"))
        );


    }

    @Then("debería ver un mensaje de error de login")
    public void validarErrorLogin() {
        assertTrue("No se mostró el mensaje de error", loginPage.isErrorVisible());
        System.out.println("Mensaje de error: " + loginPage.getErrorMessage());
         // Captura de pantalla del error de login
        navegador.getPage().screenshot(
        new Page.ScreenshotOptions().setPath(Paths.get("target/screenshots/error_login.png"))
        );

    }

}
