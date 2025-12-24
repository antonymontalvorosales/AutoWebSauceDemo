package steps;

import hooks.navegador;
import pages.CheckoutTwoPage;
import io.cucumber.java.en.*;
import static org.junit.Assert.*;

public class CheckoutTwoSteps {
    
    private final CheckoutTwoPage checkoutTwoPage;

    public CheckoutTwoSteps() {
        this.checkoutTwoPage = new CheckoutTwoPage(navegador.getPage());
    }

    @And("confirma la orden con el botón Finish")
    public void confirmarOrden() {
        assertTrue("No estamos en Checkout Step Two", checkoutTwoPage.estaEnCheckoutTwo());
        checkoutTwoPage.finalizarCompra();
    }

}
