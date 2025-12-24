package steps;

import hooks.navegador;
import pages.CheckoutOnePage;
import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import static org.junit.Assert.*;
import java.util.Map;

public class CheckoutOneSteps {
    private final CheckoutOnePage checkoutOnePage;

    public CheckoutOneSteps() {
        this.checkoutOnePage = new CheckoutOnePage(navegador.getPage());
    }

    @When("ingresa sus datos en el checkout:")
     public void ingresarDatosCheckout(DataTable dataTable) {
    assertTrue("No estamos en Checkout Step One", checkoutOnePage.estaEnCheckoutOne());

    Map<String, String> datos = dataTable.asMap(String.class, String.class);
    checkoutOnePage.ingresarDatos(datos.get("First Name"), datos.get("Last Name"), datos.get("Postal Code"));
    checkoutOnePage.continuar();
}

}
