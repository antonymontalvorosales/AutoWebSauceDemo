package steps;

import hooks.navegador;
import pages.CheckoutCompletePage;
import io.cucumber.java.en.*;
import static org.junit.Assert.*;

import java.nio.file.Paths;

import com.microsoft.playwright.Page;

public class CheckoutCompleteSteps {
    
    private final CheckoutCompletePage checkoutCompletePage;

    public CheckoutCompleteSteps() {
        this.checkoutCompletePage = new CheckoutCompletePage(navegador.getPage());
    }

    @Then("debería ver el mensaje de confirmación {string}")
    public void validarMensajeConfirmacion(String mensajeEsperado) {
        assertTrue("No estamos en Checkout Complete", checkoutCompletePage.estaEnCheckoutComplete());

        String mensajeActual = checkoutCompletePage.obtenerMensajeConfirmacion();
        assertEquals("El mensaje de confirmación no coincide", mensajeEsperado, mensajeActual);

        // Captura de pantalla de la confirmación de la compra
        navegador.getPage().screenshot(
            new Page.ScreenshotOptions().setPath(Paths.get("target/screenshots/checkout_confirmacion.png"))
        );

    }

}
